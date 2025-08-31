import com.dailyCodeBuffer.Spring.boot.tutorial.Controller.DepartmentController;
import com.dailyCodeBuffer.Spring.boot.tutorial.entity.Department;
import com.dailyCodeBuffer.Spring.boot.tutorial.error.DepartmentNotFoundException;
import com.dailyCodeBuffer.Spring.boot.tutorial.service.DepartmentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentControllerTest {

    @Mock
    private DepartmentService departmentService;

    @InjectMocks
    private DepartmentController departmentController;

    @Test
    void fetchDepartmentById_Positive() throws DepartmentNotFoundException {
        Department department = new Department();
        department.setDepartmentId(1L);
        department.setDepartmentName("IT");

        when(departmentService.fetchDepartmentById(1L)).thenReturn(department);

        Department result = departmentController.fetchDepartmentById(1L);

        assertNotNull(result);
        assertEquals("IT", result.getDepartmentName());
        assertEquals(1L, result.getDepartmentId());
    }

    @Test
    void fetchDepartmentById_DepartmentNotFoundException() throws DepartmentNotFoundException {
        when(departmentService.fetchDepartmentById(2L))
                .thenThrow(new DepartmentNotFoundException("Department not found"));

        DepartmentNotFoundException exception = assertThrows(
                DepartmentNotFoundException.class,
                () -> departmentController.fetchDepartmentById(2L)
        );

        assertEquals("Department not found", exception.getMessage());
    }
}
