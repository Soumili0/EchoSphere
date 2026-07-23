import React, { useEffect, useState } from 'react'
import {
  Box, Button, Card, Table, TableBody, TableCell, TableHead, TableRow,
  Typography, TextField, IconButton, Chip, CircularProgress,
} from '@mui/material'
import { Add, Edit, Delete } from '@mui/icons-material'
import { environmentalApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function EmissionFactorsPage() {
  const [rows, setRows] = useState([])
  const [loading, setLoading] = useState(true)
  const [keyword, setKeyword] = useState('')

  const load = async (kw = '') => {
    setLoading(true)
    try {
      const res = await environmentalApi.listEF({ keyword: kw || undefined, page: 0, size: 50 })
      setRows(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleDelete = async (id) => {
    if (!window.confirm('Delete this emission factor?')) return
    await environmentalApi.deleteEF(id)
    load(keyword)
  }

  return (
    <Box>
      <PageHeader title="Emission Factors" subtitle="Manage carbon emission factors for calculations"
        breadcrumbs={[{ label: 'Environmental', path: '/environmental' }, { label: 'Emission Factors', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Factor</Button>} />
      <Card>
        <Box sx={{ p: 2, display: 'flex', gap: 2 }}>
          <TextField size="small" placeholder="Search..." value={keyword}
            onChange={e => { setKeyword(e.target.value); load(e.target.value) }} sx={{ width: 280 }} />
        </Box>
        {loading ? <Box sx={{ p: 4, textAlign: 'center' }}><CircularProgress /></Box> : (
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>Name</TableCell>
                <TableCell>Category</TableCell>
                <TableCell>Source Type</TableCell>
                <TableCell>Factor Value</TableCell>
                <TableCell>Unit</TableCell>
                <TableCell>Status</TableCell>
                <TableCell>Actions</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rows.length === 0
                ? <TableRow><TableCell colSpan={7} align="center">No emission factors found</TableCell></TableRow>
                : rows.map(row => (
                  <TableRow key={row.id} hover>
                    <TableCell><Typography variant="body2" fontWeight={600}>{row.name}</Typography></TableCell>
                    <TableCell>{row.category}</TableCell>
                    <TableCell><Chip label={row.sourceType} size="small" /></TableCell>
                    <TableCell>{row.factorValue} {row.co2Unit || 'kgCO2e'}</TableCell>
                    <TableCell>{row.unit}</TableCell>
                    <TableCell><StatusChip status={row.status} /></TableCell>
                    <TableCell>
                      <IconButton size="small" color="primary"><Edit fontSize="small" /></IconButton>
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
