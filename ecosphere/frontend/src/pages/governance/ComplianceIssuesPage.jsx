import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Chip, CircularProgress,
} from '@mui/material'
import { Add } from '@mui/icons-material'
import { governanceApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function ComplianceIssuesPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    governanceApi.listIssues({ page: 0, size: 30 })
      .then(res => setRows(res.data.data.content || []))
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Compliance Issues" subtitle="Track and resolve governance compliance issues"
        breadcrumbs={[{ label: 'Governance', path: '/governance/policies' }, { label: 'Compliance Issues', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Issue</Button>} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Title</TableCell>
                <TableCell>Severity</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Owner</TableCell>
                <TableCell>Department</TableCell>
                <TableCell>Due Date</TableCell>
                <TableCell>Overdue</TableCell>
                <TableCell>Status</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={8} align="center">No compliance issues</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.title}</Typography></TableCell>
                    <TableCell><StatusChip status={row.severity} /></TableCell>
                    <TableCell>{row.category}</TableCell>
                    <TableCell>{row.ownerName || '—'}</TableCell>
                    <TableCell>{row.departmentName || '—'}</TableCell>
                    <TableCell>{row.dueDate}</TableCell>
                    <TableCell>
                      {row.overdueFlagged
                        ? <Chip label="Overdue" color="error" size="small" />
                        : <Chip label="On Track" color="success" size="small" />}
                    </TableCell>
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
