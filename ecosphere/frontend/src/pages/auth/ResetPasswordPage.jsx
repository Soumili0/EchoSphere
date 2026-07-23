import React, { useState } from 'react'
import { useSearchParams, useNavigate } from 'react-router-dom'
import { TextField, Button, Typography, Box, Alert } from '@mui/material'
import { authApi } from '../../services/api'

export default function ResetPasswordPage() {
  const [params] = useSearchParams()
  const navigate = useNavigate()
  const [form, setForm] = useState({ newPassword: '', confirmPassword: '' })
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')
  const token = params.get('token')

  const handleSubmit = async e => {
    e.preventDefault()
    if (form.newPassword !== form.confirmPassword) { setError('Passwords do not match'); return }
    setLoading(true)
    setError('')
    try {
      await authApi.resetPassword({ token, ...form })
      navigate('/login?reset=success')
    } catch (err) {
      setError(err.response?.data?.message || 'Reset failed. The link may be expired.')
    } finally { setLoading(false) }
  }

  if (!token) return <Alert severity="error">Invalid reset link.</Alert>

  return (
    <Box component="form" onSubmit={handleSubmit}>
      <Typography variant="h5" fontWeight={700} mb={0.5}>Reset password</Typography>
      <Typography variant="body2" color="text.secondary" mb={3}>Enter your new password below.</Typography>
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      <TextField fullWidth label="New Password" type="password" value={form.newPassword} required
        onChange={e => setForm(f => ({ ...f, newPassword: e.target.value }))} sx={{ mb: 2 }} />
      <TextField fullWidth label="Confirm Password" type="password" value={form.confirmPassword} required
        onChange={e => setForm(f => ({ ...f, confirmPassword: e.target.value }))} sx={{ mb: 3 }} />
      <Button type="submit" variant="contained" fullWidth size="large" disabled={loading}>
        {loading ? 'Resetting...' : 'Reset Password'}
      </Button>
    </Box>
  )
}
