import React, { useState } from 'react'
import {
  Box, Card, CardContent, Typography, Grid, TextField, Button,
  Avatar, Alert, Divider,
} from '@mui/material'
import { userApi, authApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import { useAuth } from '../../context/AuthContext'

export default function ProfilePage() {
  const { user, updateUser } = useAuth()
  const [form, setForm] = useState({ firstName: user?.firstName || '', lastName: user?.lastName || '', phone: '', jobTitle: '' })
  const [pwForm, setPwForm] = useState({ currentPassword: '', newPassword: '', confirmPassword: '' })
  const [saving, setSaving] = useState(false)
  const [savingPw, setSavingPw] = useState(false)
  const [msg, setMsg] = useState('')
  const [pwMsg, setPwMsg] = useState('')
  const [error, setError] = useState('')

  const handleProfileSave = async e => {
    e.preventDefault()
    setSaving(true)
    setMsg('')
    setError('')
    try {
      const res = await userApi.update(user.id, form)
      updateUser({ firstName: res.data.data.firstName, lastName: res.data.data.lastName })
      setMsg('Profile updated successfully!')
    } catch (err) {
      setError(err.response?.data?.message || 'Update failed')
    } finally { setSaving(false) }
  }

  const handlePasswordChange = async e => {
    e.preventDefault()
    if (pwForm.newPassword !== pwForm.confirmPassword) { setPwMsg('Passwords do not match'); return }
    setSavingPw(true)
    setPwMsg('')
    try {
      await authApi.changePassword(pwForm)
      setPwMsg('Password changed successfully!')
      setPwForm({ currentPassword: '', newPassword: '', confirmPassword: '' })
    } catch (err) {
      setPwMsg(err.response?.data?.message || 'Failed to change password')
    } finally { setSavingPw(false) }
  }

  return (
    <Box>
      <PageHeader title="My Profile" subtitle="Manage your account information"
        breadcrumbs={[{ label: 'Profile', path: '/profile' }]} />
      <Grid container spacing={3}>
        <Grid item xs={12} md={4}>
          <Card>
            <CardContent sx={{ textAlign: 'center', py: 4 }}>
              <Avatar src={user?.avatarUrl} sx={{ width: 96, height: 96, mx: 'auto', mb: 2,
                bgcolor: 'primary.main', fontSize: 36 }}>{user?.fullName?.[0]}</Avatar>
              <Typography variant="h6" fontWeight={700}>{user?.fullName}</Typography>
              <Typography variant="body2" color="text.secondary">{user?.email}</Typography>
              <Typography variant="caption" color="primary" fontWeight={600}
                sx={{ bgcolor: 'primary.light', px: 1.5, py: 0.25, borderRadius: 10, mt: 1, display: 'inline-block' }}>
                {user?.role?.replace('_', ' ')}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} md={8}>
          <Card sx={{ mb: 3 }}>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Edit Profile</Typography>
              {msg && <Alert severity="success" sx={{ mb: 2 }}>{msg}</Alert>}
              {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
              <Box component="form" onSubmit={handleProfileSave}>
                <Grid container spacing={2}>
                  <Grid item xs={6}>
                    <TextField fullWidth label="First Name" value={form.firstName}
                      onChange={e => setForm(f => ({ ...f, firstName: e.target.value }))} />
                  </Grid>
                  <Grid item xs={6}>
                    <TextField fullWidth label="Last Name" value={form.lastName}
                      onChange={e => setForm(f => ({ ...f, lastName: e.target.value }))} />
                  </Grid>
                  <Grid item xs={12}>
                    <TextField fullWidth label="Job Title" value={form.jobTitle}
                      onChange={e => setForm(f => ({ ...f, jobTitle: e.target.value }))} />
                  </Grid>
                  <Grid item xs={12}>
                    <TextField fullWidth label="Phone" value={form.phone}
                      onChange={e => setForm(f => ({ ...f, phone: e.target.value }))} />
                  </Grid>
                </Grid>
                <Button type="submit" variant="contained" disabled={saving} sx={{ mt: 2 }}>
                  {saving ? 'Saving...' : 'Save Changes'}
                </Button>
              </Box>
            </CardContent>
          </Card>

          <Card>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Change Password</Typography>
              {pwMsg && <Alert severity={pwMsg.includes('success') ? 'success' : 'error'} sx={{ mb: 2 }}>{pwMsg}</Alert>}
              <Box component="form" onSubmit={handlePasswordChange}>
                <Grid container spacing={2}>
                  <Grid item xs={12}>
                    <TextField fullWidth label="Current Password" type="password" value={pwForm.currentPassword} required
                      onChange={e => setPwForm(f => ({ ...f, currentPassword: e.target.value }))} />
                  </Grid>
                  <Grid item xs={6}>
                    <TextField fullWidth label="New Password" type="password" value={pwForm.newPassword} required
                      onChange={e => setPwForm(f => ({ ...f, newPassword: e.target.value }))} />
                  </Grid>
                  <Grid item xs={6}>
                    <TextField fullWidth label="Confirm Password" type="password" value={pwForm.confirmPassword} required
                      onChange={e => setPwForm(f => ({ ...f, confirmPassword: e.target.value }))} />
                  </Grid>
                </Grid>
                <Button type="submit" variant="outlined" disabled={savingPw} sx={{ mt: 2 }}>
                  {savingPw ? 'Changing...' : 'Change Password'}
                </Button>
              </Box>
            </CardContent>
          </Card>
        </Grid>
      </Grid>
    </Box>
  )
}
