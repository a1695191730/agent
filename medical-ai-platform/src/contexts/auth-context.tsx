import React, { createContext, useContext, useState, useEffect, ReactNode } from 'react'
import { AuthAPI } from '@/services/api'

interface User {
  id: number
  username: string
  nickname: string
  name: string
  email: string
  mobile: string
  avatar?: string
  sex: number
  status: number
  role?: string
  remark?: string
  isLoggedIn: boolean
}

interface AuthContextType {
  user: User | null
  isLoading: boolean
  isLoggedIn: boolean
  login: (token: string, userData: any) => void
  logout: () => Promise<void>
  updateUser: (userData: Partial<User>) => void
  clearAuthData: () => void
}

const AuthContext = createContext<AuthContextType | undefined>(undefined)

interface AuthProviderProps {
  children: ReactNode
}

export function AuthProvider({ children }: AuthProviderProps) {
  const [user, setUser] = useState<User | null>(null)
  const [isLoading, setIsLoading] = useState(true)

  useEffect(() => {
    initializeAuth()
  }, [])

  const initializeAuth = async () => {
    console.log('Initializing auth...') // 调试日志
    
    // 首先检查本地存储的用户信息
    const storedUser = localStorage.getItem('user')
    const token = localStorage.getItem('token')
    
    console.log('Stored user:', storedUser) // 调试日志
    console.log('Stored token:', token) // 调试日志
    
    if (storedUser && token) {
      try {
        const userData = JSON.parse(storedUser)
        console.log('Parsed user data:', userData) // 调试日志
        
        // 先设置本地存储的用户信息
        setUser(userData)
        
        // 然后验证token有效性
        try {
          const response = await AuthAPI.getCurrentUser()
          if (response.code === 0 && response.data) {
            const freshUserData: User = {
              ...response.data,
              name: response.data.nickname || response.data.username,
              role: response.data.remark || '普通用户',
              remark: response.data.remark,
              isLoggedIn: true
            }
            setUser(freshUserData)
            localStorage.setItem('user', JSON.stringify(freshUserData))
          } else {
            // token无效，清除本地存储
            clearAuthData()
          }
        } catch (error) {
          console.error('Failed to get current user:', error)
          // 如果API调用失败，但本地有用户信息，先使用本地信息
          // 这样即使网络有问题，用户也能看到登录状态
        }
      } catch (parseError) {
        console.error('Failed to parse stored user:', parseError)
        clearAuthData()
      }
    }
    setIsLoading(false)
  }

  const clearAuthData = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('user')
    setUser(null)
  }

  const login = (token: string, userData: any) => {
    console.log('Login called with:', { token, userData }) // 调试日志
    
    // 保存token
    localStorage.setItem('token', token)
    
    // 保存用户信息
    const user: User = {
      id: userData.id,
      username: userData.username,
      nickname: userData.nickname || userData.username,
      name: userData.nickname || userData.username,
      email: userData.email || '',
      mobile: userData.mobile || '',
      avatar: userData.avatar,
      sex: userData.sex || 0,
      status: userData.status || 1,
      role: userData.remark || '普通用户',
      remark: userData.remark,
      isLoggedIn: true
    }
    
    console.log('Setting user:', user) // 调试日志
    setUser(user)
    localStorage.setItem('user', JSON.stringify(user))
  }

  const logout = async () => {
    try {
      // 调用后端退出接口
      await AuthAPI.logout()
    } catch (error) {
      console.error('Logout API failed:', error)
    } finally {
      // 无论API调用是否成功，都清除本地数据
      clearAuthData()
    }
  }

  const updateUser = (userData: Partial<User>) => {
    if (user) {
      const updatedUser = { ...user, ...userData }
      setUser(updatedUser)
      localStorage.setItem('user', JSON.stringify(updatedUser))
    }
  }

  const value: AuthContextType = {
    user,
    isLoading,
    isLoggedIn: !!user && user.isLoggedIn,
    login,
    logout,
    updateUser,
    clearAuthData
  }

  return (
    <AuthContext.Provider value={value}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  const context = useContext(AuthContext)
  if (context === undefined) {
    throw new Error('useAuth must be used within an AuthProvider')
  }
  return context
}