import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  Container,
  Paper,
  TextField,
  Button,
  Typography,
  Box,
  Alert,
  AppBar,
  Toolbar,
} from '@mui/material';
import { useAuth } from '../../context/AuthContext';
import { validationApi } from '../../api/validationApi';
import { ValidationResponse } from '../../types/api.types';

const ValidationPage: React.FC = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [qrCode, setQrCode] = useState('');
  const [result, setResult] = useState<ValidationResponse | null>(null);
  const [error, setError] = useState('');

  const handleValidate = async () => {
    setError('');
    setResult(null);
    try {
      const response = await validationApi.validate({
        qrCode,
        location: 'Entry Gate',
        deviceInfo: navigator.userAgent,
      });
      setResult(response);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Validation failed');
    }
  };

  return (
    <>
      <AppBar position="static">
        <Toolbar>
          <Typography variant="h6" component="div" sx={{ flexGrow: 1 }}>
            TicketGo
          </Typography>
          <Button color="inherit" onClick={() => navigate('/dashboard')}>
            Dashboard
          </Button>
          <Typography variant="body1" sx={{ mr: 2, ml: 2 }}>
            {user?.username}
          </Typography>
          <Button color="inherit" onClick={logout}>
            Logout
          </Button>
        </Toolbar>
      </AppBar>
      <Container maxWidth="md" sx={{ mt: 4 }}>
        <Paper elevation={3} sx={{ padding: 4 }}>
          <Typography variant="h4" component="h1" gutterBottom align="center">
            Ticket Validation
          </Typography>
          <Box sx={{ mt: 3 }}>
            <TextField
              fullWidth
              label="QR Code"
              variant="outlined"
              multiline
              rows={4}
              value={qrCode}
              onChange={(e) => setQrCode(e.target.value)}
              placeholder="Paste QR code JSON here"
            />
            <Button
              fullWidth
              variant="contained"
              color="primary"
              sx={{ mt: 2 }}
              onClick={handleValidate}
            >
              Validate Ticket
            </Button>
          </Box>
          {error && (
            <Alert severity="error" sx={{ mt: 2 }}>
              {error}
            </Alert>
          )}
          {result && (
            <Box sx={{ mt: 3 }}>
              <Alert
                severity={result.isValid ? 'success' : 'error'}
                sx={{ mb: 2 }}
              >
                <Typography variant="h6">{result.status}</Typography>
                <Typography>{result.message}</Typography>
                {result.eventName && (
                  <Typography variant="body2">
                    Event: {result.eventName}
                  </Typography>
                )}
              </Alert>
            </Box>
          )}
        </Paper>
      </Container>
    </>
  );
};

export default ValidationPage;

