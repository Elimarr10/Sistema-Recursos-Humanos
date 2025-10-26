import { BrowserRouter, Route, Routes } from "react-router-dom";
import ListadoEmpleados from "./empleados/ListadoEmpleados";
import EditarEmpleado from "./empleados/EditarEmpleado";
import AgregarEmpleados from "./empleados/AgregarEmpleados";
import Naveg from "./plantilla/Naveg";


function App() {
  return (
    <div className="container">
<BrowserRouter>
      <Naveg/>
      <Routes>
        <Route exact path="/" element={<ListadoEmpleados/>}/>
        <Route exact path="/agregar" element={<AgregarEmpleados/>}/>
        <Route exact path="/editar/:id" element={<EditarEmpleado/>}/>
      </Routes>
    
</BrowserRouter>

    
    </div>
  );
}

export default App;
