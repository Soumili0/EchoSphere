import React from 'react'
import { Routes, Route, Navigate } from 'react-router-dom'
import { ThemeProvider, CssBaseline } from '@mui/material'
import { AuthProvider } from './context/AuthContext'
import { NotificationProvider } from './context/NotificationContext'
import { theme } from './theme/theme'
import ProtectedRoute from './routes/ProtectedRoute'
import AuthGuard from './routes/AuthGuard'
import MainLayout from './layouts/MainLayout'
import AuthLayout from './layouts/AuthLayout'

import LoginPage from './pages/auth/LoginPage'
import RegisterPage from './pages/auth/RegisterPage'
import ForgotPasswordPage from './pages/auth/ForgotPasswordPage'
import ResetPasswordPage from './pages/auth/ResetPasswordPage'

import DashboardPage from './pages/dashboard/DashboardPage'
import EnvironmentalDashboard from './pages/environmental/EnvironmentalDashboard'
import EmissionFactorsPage from './pages/environmental/EmissionFactorsPage'
import CarbonTransactionsPage from './pages/environmental/CarbonTransactionsPage'
import EnvironmentalGoalsPage from './pages/environmental/EnvironmentalGoalsPage'
import CsrActivitiesPage from './pages/social/CsrActivitiesPage'
import ParticipationsPage from './pages/social/ParticipationsPage'
import DiversityMetricsPage from './pages/social/DiversityMetricsPage'
import PoliciesPage from './pages/governance/PoliciesPage'
import AuditsPage from './pages/governance/AuditsPage'
import ComplianceIssuesPage from './pages/governance/ComplianceIssuesPage'
import ChallengesPage from './pages/gamification/ChallengesPage'
import BadgesPage from './pages/gamification/BadgesPage'
import RewardsPage from './pages/gamification/RewardsPage'
import LeaderboardPage from './pages/gamification/LeaderboardPage'
import ReportsPage from './pages/reports/ReportsPage'
import SettingsPage from './pages/settings/SettingsPage'
import ProfilePage from './pages/settings/ProfilePage'

export default function App() {
  return (
    <ThemeProvider theme={theme}>
      <CssBaseline />
      <AuthProvider>
        <NotificationProvider>
          <Routes>
            <Route element={<AuthGuard />}>
              <Route element={<AuthLayout />}>
                <Route path="/login" element={<LoginPage />} />
                <Route path="/register" element={<RegisterPage />} />
                <Route path="/forgot-password" element={<ForgotPasswordPage />} />
                <Route path="/reset-password" element={<ResetPasswordPage />} />
              </Route>
            </Route>
            <Route element={<ProtectedRoute />}>
              <Route element={<MainLayout />}>
                <Route path="/" element={<Navigate to="/dashboard" replace />} />
                <Route path="/dashboard" element={<DashboardPage />} />
                <Route path="/environmental" element={<EnvironmentalDashboard />} />
                <Route path="/environmental/emission-factors" element={<EmissionFactorsPage />} />
                <Route path="/environmental/carbon-transactions" element={<CarbonTransactionsPage />} />
                <Route path="/environmental/goals" element={<EnvironmentalGoalsPage />} />
                <Route path="/social/csr-activities" element={<CsrActivitiesPage />} />
                <Route path="/social/participations" element={<ParticipationsPage />} />
                <Route path="/social/diversity" element={<DiversityMetricsPage />} />
                <Route path="/governance/policies" element={<PoliciesPage />} />
                <Route path="/governance/audits" element={<AuditsPage />} />
                <Route path="/governance/compliance" element={<ComplianceIssuesPage />} />
                <Route path="/gamification/challenges" element={<ChallengesPage />} />
                <Route path="/gamification/badges" element={<BadgesPage />} />
                <Route path="/gamification/rewards" element={<RewardsPage />} />
                <Route path="/gamification/leaderboard" element={<LeaderboardPage />} />
                <Route path="/reports" element={<ReportsPage />} />
                <Route path="/settings" element={<SettingsPage />} />
                <Route path="/profile" element={<ProfilePage />} />
              </Route>
            </Route>
            <Route path="*" element={<Navigate to="/dashboard" replace />} />
          </Routes>
        </NotificationProvider>
      </AuthProvider>
    </ThemeProvider>
  )
}
