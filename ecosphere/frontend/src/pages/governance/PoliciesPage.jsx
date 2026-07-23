import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Chip, CircularProgress, IconButton, Tooltip,
} from '@mui/material'
import { Add, CheckCircle } from '@mui/icons-material'
import { governanceApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function PoliciesPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  const load = async () => {
    setLoading(true)
    try {
      const res = await governanceApi.listPolicies({ page: 0, size: 50 })
      setRows(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleAcknowledge = async id => {
    try {
      await governanceApi.acknowledgePolicy(id)
      alert('Policy acknowledged!')
      load()
    } catch (err) {
      alert(err.response?.data?.message || 'Already acknowledged or error occurred.')
    }
  }

  return (
    <Box>
      <PageHeader title="ESG Policies" subtitle="Manage and acknowledge governance policies"
        breadcrumbs={[{ label: 'Governance', path: '/governance/policies' }, { label: 'Policies', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Create Policy</Button>} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Code</TableCell>
                <TableCell>Title</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Effective Date</TableCell>
                <TableCell>Mandatory</TableCell>
                <TableCell>Acknowledged</TableCell>
                <TableCell>Status</TableCell>
                <TableCell>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={8} align="center">No policies found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Chip label={row.policyCode} size="small" /></TableCell>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.title}</Typography></TableCell>
                    <TableCell>{row.category}</TableCell>
                    <TableCell>{row.effectiveDate}</TableCell>
                    <TableCell><Chip label={row.mandatory ? 'Yes' : 'No'} size="small"
                      color={row.mandatory ? 'warning' : 'default'} /></TableCell>
                    <TableCell>
                      <Typography variant="body2" color="success.main">
                        {row.acknowledgedCount ?? 0} acknowledged
                      </Typography>
                    </TableCell>
                    <TableCell><StatusChip status={row.status} /></TableCell>
                    <TableCell>
                      {row.status === 'ACTIVE' && (
                        <Tooltip title="Acknowledge Policy">
                          <IconButton size="small" color="success" onClick={() => handleAcknowledge(row.id)}>
                            <CheckCircle fontSize="small" />
                          </IconButton>
                        </Tooltip>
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
