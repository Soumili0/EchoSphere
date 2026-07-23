import React from 'react'
import { Chip } from '@mui/material'

const STATUS_COLORS = {
  ACTIVE: 'success', INACTIVE: 'default', APPROVED: 'success', PENDING: 'warning',
  REJECTED: 'error', DRAFT: 'default', COMPLETED: 'success', CANCELLED: 'error',
  OPEN: 'error', IN_PROGRESS: 'warning', RESOLVED: 'success', CLOSED: 'default',
  OVERDUE: 'error', ACHIEVED: 'success', MISSED: 'error', FULFILLED: 'success',
  PLANNED: 'info', ARCHIVED: 'default', UNDER_REVIEW: 'warning', ACKNOWLEDGED: 'success',
  CRITICAL: 'error', HIGH: 'error', MEDIUM: 'warning', LOW: 'info',
  OUT_OF_STOCK: 'error',
}

export default function StatusChip({ status, size = 'small' }) {
  if (!status) return null
  return (
    <Chip label={status.replace(/_/g, ' ')} color={STATUS_COLORS[status] || 'default'}
      size={size} sx={{ fontWeight: 600, fontSize: 11 }} />
  )
}
