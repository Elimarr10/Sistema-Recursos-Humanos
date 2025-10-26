package gm.rh.Controller;

import gm.rh.Excepcion.RecursoNoEncontradoExcepcion;
import gm.rh.Model.Empleado;
import gm.rh.Services.EmpleadoService;
import gm.rh.Services.IEmpleadoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Rh-app")
@CrossOrigin(value = "http://localhost:3000")
public class EmpleadoController {
        private static final Logger logger = LoggerFactory.getLogger(
                EmpleadoController.class);

        @Autowired
        private IEmpleadoService empleadoService;

        //Obtener Empleados
        @GetMapping("/empleados")
        public List<Empleado> obtenerEmpleados(){
            var empleados= empleadoService.listarEmpleados();
            empleados.forEach(empleado -> logger.info(empleado.toString()));
            return empleados;
        }

        //Agregar Empleado
        @PostMapping("/empleados")
        public Empleado agregarEmpleado(@RequestBody Empleado empleado){
            logger.info("Empleado a agregar: "+ empleado);
            return empleadoService.guardarEmpleado(empleado);
        }

        //obtener Empleado Id
        @GetMapping("/empleados/{id}")
        public ResponseEntity<Empleado> obtenerEmpleadoPorId(@PathVariable Integer id){
        Empleado empleado= empleadoService.buscarEmpleadoPorId(id);
        if (empleado==null)
            throw  new RecursoNoEncontradoExcepcion("No se encontro el id: " + id);
        return ResponseEntity.ok(empleado);
        }

        //Editar Empleado
        @PutMapping("/empleados/{id}")
        public  ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Integer id, @RequestBody Empleado empleadoRecibido){
            Empleado empleado= empleadoService.buscarEmpleadoPorId(id);
            if (empleado==null)
                throw new RecursoNoEncontradoExcepcion("El id recibido no existe"+ id);
            empleado.setNombre(empleadoRecibido.getNombre());
            empleado.setDepartamento(empleadoRecibido.getDepartamento());
            empleado.setSueldo(empleadoRecibido.getSueldo());
            empleadoService.guardarEmpleado(empleado);
            return ResponseEntity.ok(empleado);

        }

        //Eliminar Empleado
        @DeleteMapping("/empleados/{id}")
        public ResponseEntity<Map<String, Boolean>> eliminarEmpleado(@PathVariable Integer id){
            Empleado empleado= empleadoService.buscarEmpleadoPorId(id);
            if (empleado== null)
                throw new RecursoNoEncontradoExcepcion("El id recibido no existe; "+ id);
            empleadoService.eliminarEmpleado(empleado);
            //Json {"Elñiminado: truue"}
            Map<String, Boolean> respuesta = new HashMap<>();
            respuesta.put("Eliminado", Boolean.TRUE);
            return ResponseEntity.ok(respuesta);
        }



}
