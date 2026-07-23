import React, { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import { TextField, Button, Typography, Box, Alert, InputAdornment, IconButton } from '@mui/material'
import { Visibility, VisibilityOff } from '@mui/icons-material'
import { useAuth } from '../../context/AuthContext'

export default function LoginPage() {
  const navigate = useNavigate()
  const { login } = useAuth()
  const [form, setForm] = useState({ email: '', password: '' })
  const [showPwd, setShowPwd] = useState(false)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const handleSubmit = async e => {
    e.preventDefault()
    setLoading(true)
    setError('')
    try {
      await login(form.email, form.password)
      navigate('/dashboard')
    } catch (err) {
      setError(err.response?.data?.message || 'Login failed. Please check your credentials.')
    } finally { setLoading(false) }
  }

  return (
    <Box component="form" onSubmit={handleSubmit}>
      <Typography variant="h5" fontWeight={700} mb={0.5}>Welcome back</Typography>
      <Typography variant="body2" color="text.secondary" mb={3}>Sign in to your EcoSphere account</Typography>
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      <TextField fullWidth label="Email" type="email" value={form.email} required
        onChange={e => setForm(f => ({ ...f, email: e.target.value }))} sx={{ mb: 2 }} />
      <TextField fullWidth label="Password" type={showPwd ? 'text' : 'password'} value={form.password} required
        onChange={e => setForm(f => ({ ...f, password: e.target.value }))}
        InputProps={{ endAdornment: (
          <InputAdornment position="end">
            <IconButton onClick={() => setShowPwd(s => !s)} edge="end">
              {showPwd ? <VisibilityOff /> : <Visibility />}
            </IconButton>
          </InputAdornment>
        )}}
        sx={{ mb: 1 }} />
      <Box sx={{ textAlign: 'right', mb: 3 }}>
        <Link to="/forgot-password">
          <Typography variant="body2" color="primary">Forgot password?</Typography>
        </Link>
      </Box>
      <Button type="submit" variant="contained" fullWidth size="large" disabled={loading} sx={{ mb: 2, py: 1.5 }}>
        {loading ? 'Signing in...' : 'Sign In'}
      </Button>
      <Typography variant="body2" textAlign="center" color="text.secondary">
        Don't have an account?{' '}
        <Link to="/register"><Typography component="span" color="primary" variant="body2" fontWeight={600}>Register</Typography></Link>
      </Typography>
    </Box>
  )
}
