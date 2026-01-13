import { useEffect, useState } from 'react';
import axios from 'axios';

const API_URL = "http://localhost:8080/api/usuarios";

function App() {
  const [usuarios, setUsuarios] = useState([]);
  // Estado para el formulario basado en tu modelo Java
  const [nuevoUsuario, setNuevoUsuario] = useState({
    nombre: '', email: '', password: '', edad: '', telefono: ''
  });

  // 1. Cargar usuarios (GET)
  const cargarUsuarios = async () => {
    try {
      const res = await axios.get(API_URL);
      setUsuarios(res.data);
    } catch (err) {
      console.error("Error al cargar", err);
    }
  };

  useEffect(() => { cargarUsuarios(); }, []);

  // 2. Crear usuario (POST) - Manejo de evento Submit
  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post(API_URL, nuevoUsuario);
      alert("Usuario creado correctamente");
      setNuevoUsuario({ nombre: '', email: '', password: '', edad: '', telefono: '' });
      cargarUsuarios(); // Actualiza la lista
    } catch (err) {
      alert("Error: " + (err.response?.data?.error || "No se pudo crear"));
    }
  };

  // 3. Eliminar usuario (DELETE) - Manejo de evento Click
  const handleEliminar = async (id) => {
    if (window.confirm("¿Seguro que deseas eliminar este usuario?")) {
      try {
        await axios.delete(`${API_URL}/${id}`);
        cargarUsuarios(); // Actualiza la interfaz dinámicamente
      } catch (err) {
        console.error("Error al eliminar", err);
      }
    }
  };

  return (
    <div style={{ padding: '40px', fontFamily: 'Arial' }}>
      <h1>Gestión de Usuarios</h1>

      {/* Formulario de Creación */}
      <section style={{ marginBottom: '30px', border: '1px solid #ddd', padding: '20px' }}>
        <h2>Crear Nuevo Usuario</h2>
        <form onSubmit={handleSubmit} style={{ display: 'flex', flexDirection: 'column', gap: '10px', maxWidth: '300px' }}>
          <input type="text" placeholder="Nombre" value={nuevoUsuario.nombre} onChange={e => setNuevoUsuario({...nuevoUsuario, nombre: e.target.value})} required />
          <input type="email" placeholder="Email" value={nuevoUsuario.email} onChange={e => setNuevoUsuario({...nuevoUsuario, email: e.target.value})} required />
          <input type="password" placeholder="Password" value={nuevoUsuario.password} onChange={e => setNuevoUsuario({...nuevoUsuario, password: e.target.value})} required />
          <input type="number" placeholder="Edad" value={nuevoUsuario.edad} onChange={e => setNuevoUsuario({...nuevoUsuario, edad: e.target.value})} required />
          <input type="text" placeholder="Teléfono" value={nuevoUsuario.telefono} onChange={e => setNuevoUsuario({...nuevoUsuario, telefono: e.target.value})} />
          <button type="submit" style={{ backgroundColor: '#28a745', color: 'white', border: 'none', padding: '10px' }}>Registrar</button>
        </form>
      </section>

      {/* Lista de Usuarios con opción de Eliminar */}
      <section>
        <h2>Usuarios Registrados</h2>
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(250px, 1fr))', gap: '20px' }}>
          {usuarios.map(u => (
            <div key={u.id} style={{ border: '1px solid #ccc', padding: '15px', borderRadius: '8px' }}>
              <p><strong>{u.nombre}</strong></p>
              <p>Email: {u.email}</p>
              <p>Edad: {u.edad} | Tel: {u.telefono || 'N/A'}</p>
              <button 
                onClick={() => handleEliminar(u.id)} 
                style={{ backgroundColor: '#dc3545', color: 'white', border: 'none', padding: '5px 10px', cursor: 'pointer' }}
              >
                Eliminar
              </button>
            </div>
          ))}
        </div>
      </section>
    </div>
  );
}
export default App;