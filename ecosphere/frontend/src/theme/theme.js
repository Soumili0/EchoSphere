import { createTheme } from '@mui/material/styles'

export const theme = createTheme({
  palette: {
    mode: 'light',
    primary:    { main: '#2e7d32', light: '#60ad5e', dark: '#005005', contrastText: '#fff' },
    secondary:  { main: '#1565c0', light: '#5e92f3', dark: '#003c8f', contrastText: '#fff' },
    success:    { main: '#43a047' },
    warning:    { main: '#fb8c00' },
    error:      { main: '#e53935' },
    info:       { main: '#0288d1' },
    background: { default: '#f5f7fa', paper: '#ffffff' },
    text:       { primary: '#1a1a2e', secondary: '#546e7a' },
  },
  typography: {
    fontFamily: "'Inter','Roboto','Helvetica Neue',Arial,sans-serif",
    h4: { fontWeight: 700 }, h5: { fontWeight: 700 }, h6: { fontWeight: 600 },
    subtitle1: { fontWeight: 500 },
  },
  shape: { borderRadius: 12 },
  components: {
    MuiButton:  { styleOverrides: { root: { textTransform: 'none', borderRadius: 8, fontWeight: 600 } } },
    MuiCard:    { styleOverrides: { root: { borderRadius: 16, boxShadow: '0 2px 12px rgba(0,0,0,0.08)' } } },
    MuiPaper:   { styleOverrides: { root: { borderRadius: 12 } } },
    MuiChip:    { styleOverrides: { root: { borderRadius: 8, fontWeight: 500 } } },
  },
})
