import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Chip, CircularProgress,
} from '@mui/material'
import { Add } from '@mui/icons-material'
import { governanceApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function AuditsPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    governanceApi.listAudits({ page: 0, size: 30 })
      .then(res => setRows(res.data.data.content || []))
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Audits" subtitle="Governance and compliance audits"
        breadcrumbs={[{ label: 'Governance', path: '/governance/policies' }, { label: 'Audits', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Create Audit</Button>} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Code</TableCell>
                <TableCell>Title</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Department</TableCell>
                <TableCell>Lead Auditor</TableCell>
                <TableCell>Audit Date</TableCell>
                <TableCell>Score</TableCell>
                <TableCell>Status</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={8} align="center">No audits found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Chip label={row.auditCode} size="small" /></TableCell>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.title}</Typography></TableCell>
                    <TableCell>{row.category}</TableCell>
                    <TableCell>{row.departmentName || '—'}</TableCell>
                    <TableCell>{row.leadAuditorName || '—'}</TableCell>
                    <TableCell>{row.auditDate}</TableCell>
                    <TableCell>{row.score != null ? `${Number(row.score).toFixed(1)}%` : '—'}</TableCell>
                    <TableCell><StatusChip status={row.status} /></TableCell>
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
