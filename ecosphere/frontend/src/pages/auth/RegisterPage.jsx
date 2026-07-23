import React, { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import { TextField, Button, Typography, Box, Alert, Grid } from '@mui/material'
import { authApi } from '../../services/api'
import { useAuth } from '../../context/AuthContext'

export default function RegisterPage() {
  const navigate = useNavigate()
  const { login } = useAuth()
  const [form, setForm] = useState({ employeeId: '', firstName: '', lastName: '', email: '', password: '', confirmPassword: '' })
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')
  const [fieldErrors, setFieldErrors] = useState({})
  const set = (k, v) => setForm(f => ({ ...f, [k]: v }))

  const handleSubmit = async e => {
    e.preventDefault()
    if (form.password !== form.confirmPassword) {
      setFieldErrors({ confirmPassword: 'Passwords do not match' })
      setError('Passwords do not match')
      return
    }
    setLoading(true)
    setError('')
    setFieldErrors({})
    try {
      await authApi.register(form)
      await login(form.email, form.password)
      navigate('/dashboard')
    } catch (err) {
      const response = err.response?.data
      if (err.response?.status === 422 && response?.data) {
        setFieldErrors(response.data)
        setError(response.message || 'Validation failed. Please fix the highlighted fields.')
      } else {
        setError(response?.message || 'Registration failed.')
      }
    } finally { setLoading(false) }
  }

  return (
    <Box component="form" onSubmit={handleSubmit}>
      <Typography variant="h5" fontWeight={700} mb={0.5}>Create account</Typography>
      <Typography variant="body2" color="text.secondary" mb={3}>Join EcoSphere today</Typography>
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      <Grid container spacing={2}>
        <Grid item xs={6}>
          <TextField
            fullWidth
            label="First Name"
            value={form.firstName}
            required
            error={Boolean(fieldErrors.firstName)}
            helperText={fieldErrors.firstName || ''}
            onChange={e => set('firstName', e.target.value)}
          />
        </Grid>
        <Grid item xs={6}>
          <TextField
            fullWidth
            label="Last Name"
            value={form.lastName}
            required
            error={Boolean(fieldErrors.lastName)}
            helperText={fieldErrors.lastName || ''}
            onChange={e => set('lastName', e.target.value)}
          />
        </Grid>
        <Grid item xs={12}>
          <TextField
            fullWidth
            label="Employee ID"
            value={form.employeeId}
            required
            error={Boolean(fieldErrors.employeeId)}
            helperText={fieldErrors.employeeId || ''}
            onChange={e => set('employeeId', e.target.value)}
          />
        </Grid>
        <Grid item xs={12}>
          <TextField
            fullWidth
            label="Email"
            type="email"
            value={form.email}
            required
            error={Boolean(fieldErrors.email)}
            helperText={fieldErrors.email || ''}
            onChange={e => set('email', e.target.value)}
          />
        </Grid>
        <Grid item xs={12}>
          <TextField
            fullWidth
            label="Password"
            type="password"
            value={form.password}
            required
            error={Boolean(fieldErrors.password)}
            helperText={fieldErrors.password || 'Min 8 chars, upper+lower+digit+special'}
            onChange={e => set('password', e.target.value)}
          />
        </Grid>
        <Grid item xs={12}>
          <TextField
            fullWidth
            label="Confirm Password"
            type="password"
            value={form.confirmPassword}
            required
            error={Boolean(fieldErrors.confirmPassword)}
            helperText={fieldErrors.confirmPassword || ''}
            onChange={e => set('confirmPassword', e.target.value)}
          />
        </Grid>
      </Grid>
      <Button type="submit" variant="contained" fullWidth size="large" disabled={loading} sx={{ mt: 3, mb: 2, py: 1.5 }}>
        {loading ? 'Creating account...' : 'Create Account'}
      </Button>
      <Typography variant="body2" textAlign="center" color="text.secondary">
        Already have an account?{' '}
        <Link to="/login"><Typography component="span" color="primary" variant="body2" fontWeight={600}>Sign in</Typography></Link>
      </Typography>
    </Box>
  )
}
