import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import ProtectedRoute from './components/common/ProtectedRoute';
import Header from './components/common/Header';
import Footer from './components/common/Footer';
import Home from './pages/Home';
import Login from './pages/Login';
import Register from './pages/Register';
import AnimalCatalog from './components/client/AnimalCatalog';
import Profile from './components/client/Profile';
import AdminLayout from './components/admin/AdminLayout';
import AdminAnimals from './components/admin/AdminAnimals';
import AdminApplications from './components/admin/AdminApplications';
import AdminConsultations from './components/admin/AdminConsultations';
import AdminMedicalRecords from './components/admin/AdminMedicalRecords';
import AdminClients from './components/admin/AdminClients';
import AdminReports from './components/admin/AdminReports';
import NotFound from './pages/NotFound';
import './index.css';

function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <Header />
        <main>
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/login" element={<Login />} />
            <Route path="/register" element={<Register />} />
            <Route path="/animals" element={<AnimalCatalog />} />
            <Route
              path="/profile"
              element={
                <ProtectedRoute>
                  <Profile />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin"
              element={
                <ProtectedRoute roles={['EMPLOYEE', 'ADMIN']}>
                  <AdminLayout />
                </ProtectedRoute>
              }
            >
              <Route index element={<AdminAnimals />} />
              <Route path="animals" element={<AdminAnimals />} />
              <Route path="applications" element={<AdminApplications />} />
              <Route path="consultations" element={<AdminConsultations />} />
              <Route path="medical-records" element={<AdminMedicalRecords />} />
              <Route path="clients" element={<AdminClients />} />
              <Route path="reports" element={<AdminReports />} />
            </Route>
            <Route path="*" element={<NotFound />} />
          </Routes>
        </main>
        <Footer />
      </BrowserRouter>
    </AuthProvider>
  );
}

export default App;