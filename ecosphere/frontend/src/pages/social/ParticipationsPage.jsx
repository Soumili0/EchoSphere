import React, { useEffect, useState } from 'react'
import {
  Box, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Button, CircularProgress,
} from '@mui/material'
import { socialApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'
import { useAuth } from '../../context/AuthContext'

export default function ParticipationsPage() {
  const { user, isAdmin, isEsgManager, isHrManager } = useAuth()
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  const canApprove = isAdmin || isEsgManager || isHrManager

  const load = async () => {
    setLoading(true)
    try {
      const params = canApprove ? {} : { employeeId: user?.id }
      const res = await socialApi.listParticipations({ ...params, page: 0, size: 50 })
      setRows(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleApprove = async (id, approved) => {
    await socialApi.approveParticipation(id, { approved })
    load()
  }

  return (
    <Box>
      <PageHeader title="CSR Participations" subtitle="Track employee participation in CSR activities"
        breadcrumbs={[{ label: 'Social', path: '/social/csr-activities' }, { label: 'Participations', path: '#' }]} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Employee</TableCell>
                <TableCell>Activity</TableCell>
                <TableCell>Status</TableCell>
                <TableCell>Points Earned</TableCell>
                <TableCell>Completion Date</TableCell>
                {canApprove && <TableCell>Actions</TableCell>}
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={6} align="center">No participations found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell>{row.employeeName}</TableCell>
                    <TableCell>{row.activityTitle}</TableCell>
                    <TableCell><StatusChip status={row.approvalStatus} /></TableCell>
                    <TableCell>{row.pointsEarned ?? 0}</TableCell>
                    <TableCell>{row.completionDate || '—'}</TableCell>
                    {canApprove && row.approvalStatus === 'PENDING' && (
                      <TableCell>
                        <Button size="small" variant="contained" color="success"
                          onClick={() => handleApprove(row.id, true)} sx={{ mr: 1 }}>Approve</Button>
                        <Button size="small" variant="outlined" color="error"
                          onClick={() => handleApprove(row.id, false)}>Reject</Button>
                      </TableCell>
                    )}
                    {canApprove && row.approvalStatus !== 'PENDING' && <TableCell>—</TableCell>}
                  </TableRow>
                ))
              }
            </TableBody>
          </Table>
        )}
      </Card>
    </Box>
  )
}
