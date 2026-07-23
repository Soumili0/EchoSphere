import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Chip, CircularProgress, IconButton, Avatar,
} from '@mui/material'
import { Add, People, Delete } from '@mui/icons-material'
import { socialApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function CsrActivitiesPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  const load = async () => {
    setLoading(true)
    try {
      const res = await socialApi.listCSR({ page: 0, size: 30 })
      setRows(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleJoin = async (id) => {
    try {
      await socialApi.joinCSR(id, null)
      alert('Joined successfully!')
      load()
    } catch (err) {
      alert(err.response?.data?.message || 'Could not join.')
    }
  }

  return (
    <Box>
      <PageHeader title="CSR Activities" subtitle="Corporate social responsibility initiatives"
        breadcrumbs={[{ label: 'Social', path: '/social/csr-activities' }, { label: 'CSR Activities', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Create Activity</Button>} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Title</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Date</TableCell>
                <TableCell>Points</TableCell>
                <TableCell>Participants</TableCell>
                <TableCell>Evidence</TableCell>
                <TableCell>Status</TableCell>
                <TableCell>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={8} align="center">No CSR activities found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.title}</Typography></TableCell>
                    <TableCell>{row.categoryName || '—'}</TableCell>
                    <TableCell>{row.activityDate}</TableCell>
                    <TableCell><Chip label={`+${row.pointsReward} pts`} color="success" size="small" /></TableCell>
                    <TableCell>
                      <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                        <People fontSize="small" color="action" />
                        <Typography variant="body2">{row.participantCount ?? 0}</Typography>
                      </Box>
                    </TableCell>
                    <TableCell>
                      <Chip label={row.evidenceRequired ? 'Required' : 'Optional'} size="small"
                        color={row.evidenceRequired ? 'warning' : 'default'} />
                    </TableCell>
                    <TableCell><StatusChip status={row.status} /></TableCell>
                    <TableCell>
                      {row.status === 'ACTIVE' && (
                        <Button size="small" variant="outlined" onClick={() => handleJoin(row.id)}>Join</Button>
                      )}
                    </TableCell>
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
