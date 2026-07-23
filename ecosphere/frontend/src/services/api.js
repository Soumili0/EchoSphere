import axios from 'axios'

const BASE_URL = '/api'

const api = axios.create({
  baseURL: BASE_URL,
  headers: { 'Content-Type': 'application/json' },
})

api.interceptors.request.use(config => {
  const token = localStorage.getItem('ecosphere_access_token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

api.interceptors.response.use(
  res => res,
  async error => {
    const original = error.config
    // Suppress logging for 422 errors on non-critical endpoints (preflight checks)
    if (error.response?.status === 422) {
      return Promise.reject(error)
    }
    if (error.response?.status === 401 && !original._retry) {
      original._retry = true
      const refreshToken = localStorage.getItem('ecosphere_refresh_token')
      if (refreshToken) {
        try {
          const res = await axios.post(`${BASE_URL}/auth/refresh-token`, { refreshToken })
          const { accessToken, refreshToken: newRT } = res.data.data
          localStorage.setItem('ecosphere_access_token', accessToken)
          localStorage.setItem('ecosphere_refresh_token', newRT)
          original.headers.Authorization = `Bearer ${accessToken}`
          return api(original)
        } catch {
          localStorage.clear()
          window.location.href = '/login'
        }
      }
    }
    return Promise.reject(error)
  }
)

export const authApi = {
  login:          d  => api.post('/auth/login', d),
  register:       d  => api.post('/auth/register', d),
  logout:         d  => api.post('/auth/logout', d),
  refreshToken:   d  => api.post('/auth/refresh-token', d),
  forgotPassword: d  => api.post('/auth/forgot-password', d),
  resetPassword:  d  => api.post('/auth/reset-password', d),
  changePassword: d  => api.post('/auth/change-password', d),
  me:             () => api.get('/auth/me'),
}

export const userApi = {
  list:           p      => api.get('/users', { params: p }),
  getById:        id     => api.get(`/users/${id}`),
  me:             ()     => api.get('/users/me'),
  update:         (id,d) => api.put(`/users/${id}`, d),
  updateRole:     (id,r) => api.patch(`/users/${id}/role`, { role: r }),
  deactivate:     id     => api.patch(`/users/${id}/deactivate`),
  activate:       id     => api.patch(`/users/${id}/activate`),
  delete:         id     => api.delete(`/users/${id}`),
  uploadAvatar:   (id,f) => api.post(`/users/${id}/avatar`, f, { headers: { 'Content-Type': 'multipart/form-data' } }),
  leaderboard:    p      => api.get('/users/leaderboard', { params: p }),
  deptLeaderboard:(dId,p)=> api.get(`/users/leaderboard/department/${dId}`, { params: p }),
}

export const environmentalApi = {
  listEF:   p      => api.get('/environmental/emission-factors', { params: p }),
  getEF:    id     => api.get(`/environmental/emission-factors/${id}`),
  createEF: d      => api.post('/environmental/emission-factors', d),
  updateEF: (id,d) => api.put(`/environmental/emission-factors/${id}`, d),
  deleteEF: id     => api.delete(`/environmental/emission-factors/${id}`),
  listCT:   p      => api.get('/environmental/carbon-transactions', { params: p }),
  getCT:    id     => api.get(`/environmental/carbon-transactions/${id}`),
  createCT: d      => api.post('/environmental/carbon-transactions', d),
  updateCT: (id,d) => api.put(`/environmental/carbon-transactions/${id}`, d),
  deleteCT: id     => api.delete(`/environmental/carbon-transactions/${id}`),
  summaryEmissions: p => api.get('/environmental/carbon-transactions/summary', { params: p }),
  listGoals:    p      => api.get('/environmental/goals', { params: p }),
  getGoal:      id     => api.get(`/environmental/goals/${id}`),
  createGoal:   d      => api.post('/environmental/goals', d),
  updateGoal:   (id,d) => api.put(`/environmental/goals/${id}`, d),
  updateProgress:(id,v) => api.patch(`/environmental/goals/${id}/progress`, { currentValue: v }),
  deleteGoal:   id     => api.delete(`/environmental/goals/${id}`),
}

export const socialApi = {
  listCSR:         p       => api.get('/social/csr-activities', { params: p }),
  getCSR:          id      => api.get(`/social/csr-activities/${id}`),
  createCSR:       d       => api.post('/social/csr-activities', d),
  updateCSR:       (id,d)  => api.put(`/social/csr-activities/${id}`, d),
  updateCSRStatus: (id,s)  => api.patch(`/social/csr-activities/${id}/status`, { status: s }),
  deleteCSR:       id      => api.delete(`/social/csr-activities/${id}`),
  joinCSR: (id, f) => {
    const form = new FormData()
    if (f) form.append('proof', f)
    return api.post(`/social/csr-activities/${id}/join`, form, { headers: { 'Content-Type': 'multipart/form-data' } })
  },
  listParticipations:   p      => api.get('/social/participations', { params: p }),
  approveParticipation: (id,d) => api.patch(`/social/participations/${id}/approve`, d),
  listDiversity:   p      => api.get('/social/diversity-metrics', { params: p }),
  createDiversity: d      => api.post('/social/diversity-metrics', d),
  updateDiversity: (id,d) => api.put(`/social/diversity-metrics/${id}`, d),
  deleteDiversity: id     => api.delete(`/social/diversity-metrics/${id}`),
}

export const governanceApi = {
  listPolicies:     p      => api.get('/governance/policies', { params: p }),
  getPolicy:        id     => api.get(`/governance/policies/${id}`),
  createPolicy:     d      => api.post('/governance/policies', d),
  updatePolicy:     (id,d) => api.put(`/governance/policies/${id}`, d),
  deletePolicy:     id     => api.delete(`/governance/policies/${id}`),
  acknowledgePolicy:id     => api.post(`/governance/policies/${id}/acknowledge`),
  getPolicyAcks:    id     => api.get(`/governance/policies/${id}/acknowledgements`),
  myAcks:           ()     => api.get('/governance/my-acknowledgements'),
  listAudits:  p      => api.get('/governance/audits', { params: p }),
  getAudit:    id     => api.get(`/governance/audits/${id}`),
  createAudit: d      => api.post('/governance/audits', d),
  updateAudit: (id,d) => api.put(`/governance/audits/${id}`, d),
  deleteAudit: id     => api.delete(`/governance/audits/${id}`),
  listIssues:  p      => api.get('/governance/compliance-issues', { params: p }),
  getIssue:    id     => api.get(`/governance/compliance-issues/${id}`),
  createIssue: d      => api.post('/governance/compliance-issues', d),
  updateIssue: (id,d) => api.put(`/governance/compliance-issues/${id}`, d),
  deleteIssue: id     => api.delete(`/governance/compliance-issues/${id}`),
}

export const gamificationApi = {
  listChallenges:      p       => api.get('/gamification/challenges', { params: p }),
  getChallenge:        id      => api.get(`/gamification/challenges/${id}`),
  createChallenge:     d       => api.post('/gamification/challenges', d),
  updateChallenge:     (id,d)  => api.put(`/gamification/challenges/${id}`, d),
  updateChallengeStatus:(id,s) => api.patch(`/gamification/challenges/${id}/status`, { status: s }),
  deleteChallenge:     id      => api.delete(`/gamification/challenges/${id}`),
  joinChallenge: (id, f) => {
    const form = new FormData()
    if (f) form.append('proof', f)
    return api.post(`/gamification/challenges/${id}/join`, form, { headers: { 'Content-Type': 'multipart/form-data' } })
  },
  listChallengeParticipations: p => api.get('/gamification/challenge-participations', { params: p }),
  approveChallenge:    (id,d) => api.patch(`/gamification/challenge-participations/${id}/approve`, d),
  listBadges:          ()     => api.get('/gamification/badges'),
  getBadge:            id     => api.get(`/gamification/badges/${id}`),
  createBadge:         d      => api.post('/gamification/badges', d),
  updateBadge:         (id,d) => api.put(`/gamification/badges/${id}`, d),
  deleteBadge:         id     => api.delete(`/gamification/badges/${id}`),
  myBadges:            ()     => api.get('/gamification/my-badges'),
  employeeBadges:      id     => api.get(`/gamification/employees/${id}/badges`),
  awardBadge:          (eId,bId) => api.post(`/gamification/employees/${eId}/badges/${bId}/award`),
  listRewards:         p      => api.get('/gamification/rewards', { params: p }),
  getReward:           id     => api.get(`/gamification/rewards/${id}`),
  createReward:        d      => api.post('/gamification/rewards', d),
  updateReward:        (id,d) => api.put(`/gamification/rewards/${id}`, d),
  deleteReward:        id     => api.delete(`/gamification/rewards/${id}`),
  redeemReward:        id     => api.post(`/gamification/rewards/${id}/redeem`),
  listRedemptions:     p      => api.get('/gamification/redemptions', { params: p }),
  fulfillRedemption:   id     => api.patch(`/gamification/redemptions/${id}/fulfill`),
}

export const dashboardApi = {
  overview:     ()  => api.get('/dashboard/overview'),
  environmental: p  => api.get('/dashboard/environmental', { params: p }),
  deptScores:   p   => api.get('/dashboard/department-scores', { params: p }),
}

export const notificationApi = {
  list:           p  => api.get('/notifications', { params: p }),
  getUnreadCount: () => api.get('/notifications/unread-count'),
  markRead:       id => api.patch(`/notifications/${id}/read`),
  markAllRead:    () => api.patch('/notifications/read-all'),
  delete:         id => api.delete(`/notifications/${id}`),
  getSettings:    () => api.get('/notifications/settings'),
  updateSettings: d  => api.put('/notifications/settings', d),
}

export const settingsApi = {
  listDepts:      p       => api.get('/settings/departments', { params: p }),
  allDepts:       ()      => api.get('/settings/departments/all'),
  getDept:        id      => api.get(`/settings/departments/${id}`),
  createDept:     d       => api.post('/settings/departments', d),
  updateDept:     (id,d)  => api.put(`/settings/departments/${id}`, d),
  deleteDept:     id      => api.delete(`/settings/departments/${id}`),
  listCategories: p       => api.get('/settings/categories', { params: p }),
  createCategory: d       => api.post('/settings/categories', d),
  updateCategory: (id,d)  => api.put(`/settings/categories/${id}`, d),
  deleteCategory: id      => api.delete(`/settings/categories/${id}`),
  getConfig:      ()      => api.get('/settings/esg-config'),
  updateConfig:   (key,d) => api.put(`/settings/esg-config/${key}`, d),
}

export const reportApi = {
  envExcel:       p  => api.get('/reports/environmental/excel', { params: p, responseType: 'blob' }),
  envCsv:         p  => api.get('/reports/environmental/csv',   { params: p, responseType: 'blob' }),
  deptScoreExcel: p  => api.get('/reports/department-scores/excel', { params: p, responseType: 'blob' }),
  leaderboardCsv: () => api.get('/reports/leaderboard/csv', { responseType: 'blob' }),
}

export default api
