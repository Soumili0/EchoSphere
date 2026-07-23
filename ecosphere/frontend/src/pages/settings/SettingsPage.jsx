import React, { useEffect, useState } from 'react'
import {
  Box, Card, CardContent, Typography, Tabs, Tab, Table, TableBody,
  TableCell, TableHead, TableRow, Button, CircularProgress,
} from '@mui/material'
import { Add } from '@mui/icons-material'
import { settingsApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function SettingsPage() {
  const [tab, setTab] = useState(0)
  const [departments, setDepartments] = useState([])
  const [categories, setCategories] = useState([])
  const [configs, setConfigs] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    setLoading(true)
    Promise.all([
      settingsApi.allDepts(),
      settingsApi.listCategories({}),
      settingsApi.getConfig(),
    ]).then(([d, c, cfg]) => {
      setDepartments(d.data.data || [])
      setCategories(c.data.data || [])
      setConfigs(cfg.data.data || [])
    }).catch(console.error).finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Settings" subtitle="Platform configuration and administration" />
      <Card>
        <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
          <Tabs value={tab} onChange={(_, v) => setTab(v)}>
            <Tab label="Departments" />
            <Tab label="Categories" />
            <Tab label="ESG Config" />
          </Tabs>
        </Box>
        <CardContent>
          {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
            <>
              {/* Departments */}
              {tab === 0 && (
                <>
                  <Box sx={{ display: 'flex', justifyContent: 'flex-end', mb: 2 }}>
                    <Button variant="contained" startIcon={<Add />}>Add Department</Button>
                  </Box>
                  <Table>
                    <TableHead>
                      <TableRow>
                        <TableCell>Name</TableCell>
                        <TableCell>Code</TableCell>
                        <TableCell>Head</TableCell>
                        <TableCell>Parent</TableCell>
                        <TableCell>Status</TableCell>
                      </TableRow>
                    </TableHead>
                    <TableBody>
                      {departments.map(d => (
                        <TableRow key={d.id} hover>
                          <TableCell>{d.name}</TableCell>
                          <TableCell>{d.code}</TableCell>
                          <TableCell>{d.headName || '—'}</TableCell>
                          <TableCell>{d.parentName || '—'}</TableCell>
                          <TableCell><StatusChip status={d.status} /></TableCell>
                        </TableRow>
                      ))}
                    </TableBody>
                  </Table>
                </>
              )}

              {/* Categories */}
              {tab === 1 && (
                <>
                  <Box sx={{ display: 'flex', justifyContent: 'flex-end', mb: 2 }}>
                    <Button variant="contained" startIcon={<Add />}>Add Category</Button>
                  </Box>
                  <Table>
                    <TableHead>
                      <TableRow>
                        <TableCell>Name</TableCell>
                        <TableCell>Code</TableCell>
                        <TableCell>Type</TableCell>
                        <TableCell>Status</TableCell>
                      </TableRow>
                    </TableHead>
                    <TableBody>
                      {categories.map(c => (
                        <TableRow key={c.id} hover>
                          <TableCell>{c.name}</TableCell>
                          <TableCell>{c.code}</TableCell>
                          <TableCell>{c.type}</TableCell>
                          <TableCell><StatusChip status={c.status} /></TableCell>
                        </TableRow>
                      ))}
                    </TableBody>
                  </Table>
                </>
              )}

              {/* ESG Config */}
              {tab === 2 && (
                <Table>
                  <TableHead>
                    <TableRow>
                      <TableCell>Key</TableCell>
                      <TableCell>Value</TableCell>
                      <TableCell>Description</TableCell>
                    </TableRow>
                  </TableHead>
                  <TableBody>
                    {configs.map(c => (
                      <TableRow key={c.id} hover>
                        <TableCell><Typography variant="body2" fontFamily="monospace">{c.configKey}</Typography></TableCell>
                        <TableCell><Typography variant="body2" fontWeight={600}>{c.configValue}</Typography></TableCell>
                        <TableCell>{c.description || '—'}</TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              )}
            </>
          )}
        </CardContent>
      </Card>
    </Box>
  )
}
