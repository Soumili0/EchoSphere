import React, { useState } from 'react'
import { Link } from 'react-router-dom'
import { TextField, Button, Typography, Box, Alert } from '@mui/material'
import { authApi } from '../../services/api'

export default function ForgotPasswordPage() {
  const [email, setEmail] = useState('')
  const [loading, setLoading] = useState(false)
  const [sent, setSent] = useState(false)
  const [error, setError] = useState('')

  const handleSubmit = async e => {
    e.preventDefault()
    setLoading(true)
    setError('')
    try {
      await authApi.forgotPassword({ email })
      setSent(true)
    } catch { setError('Something went wrong. Please try again.') }
    finally { setLoading(false) }
  }

  if (sent) return (
    <Box>
      <Alert severity="success" sx={{ mb: 2 }}>If that email exists, a reset link has been sent.</Alert>
      <Link to="/login"><Typography color="primary" variant="body2">← Back to login</Typography></Link>
    </Box>
  )

  return (
    <Box component="form" onSubmit={handleSubmit}>
      <Typography variant="h5" fontWeight={700} mb={0.5}>Forgot password?</Typography>
      <Typography variant="body2" color="text.secondary" mb={3}>Enter your email and we'll send a reset link.</Typography>
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
      <TextField fullWidth label="Email" type="email" value={email} required onChange={e => setEmail(e.target.value)} sx={{ mb: 3 }} />
      <Button type="submit" variant="contained" fullWidth size="large" disabled={loading} sx={{ mb: 2 }}>
        {loading ? 'Sending...' : 'Send Reset Link'}
      </Button>
      <Link to="/login"><Typography color="primary" variant="body2" textAlign="center">← Back to login</Typography></Link>
    </Box>
  )
}
