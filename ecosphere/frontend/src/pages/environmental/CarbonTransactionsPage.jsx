import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, Chip, CircularProgress, IconButton,
} from '@mui/material'
import { Add, Delete } from '@mui/icons-material'
import { environmentalApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'

export default function CarbonTransactionsPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)

  const load = async () => {
    setLoading(true)
    try {
      const res = await environmentalApi.listCT({ page: 0, size: 50 })
      setRows(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleDelete = async id => {
    if (!window.confirm('Delete this transaction?')) return
    await environmentalApi.deleteCT(id)
    load()
  }

  return (
    <Box>
      <PageHeader title="Carbon Transactions" subtitle="Track carbon emissions from all operational sources"
        breadcrumbs={[{ label: 'Environmental', path: '/environmental' }, { label: 'Carbon Transactions', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Transaction</Button>} />
      <Card>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Reference No</TableCell>
                <TableCell>Date</TableCell>
                <TableCell>Source Type</TableCell>
                <TableCell>Department</TableCell>
                <TableCell>Emission Value</TableCell>
                <TableCell>Auto Calc</TableCell>
                <TableCell>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={7} align="center">No transactions found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.referenceNo}</Typography></TableCell>
                    <TableCell>{row.transactionDate}</TableCell>
                    <TableCell><Chip label={row.sourceType} size="small" color="info" /></TableCell>
                    <TableCell>{row.departmentName || '—'}</TableCell>
                    <TableCell><Typography color="error" fontWeight={600}>{Number(row.emissionValue).toFixed(3)} {row.co2Unit}</Typography></TableCell>
                    <TableCell><Chip label={row.autoCalculated ? 'Auto' : 'Manual'} size="small" color={row.autoCalculated ? 'success' : 'default'} /></TableCell>
                    <TableCell>
                      <IconButton size="small" color="error" onClick={() => handleDelete(row.id)}><Delete fontSize="small" /></IconButton>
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
