package appointments.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.hibernate.validator.constraints.pl.NIP;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import appointments.entity.AppointmentEntity;
import appointments.repository.AppointmentRepository;

@ExtendWith(MockitoExtension.class)
public class AppointmentServiceImplTest {
    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    @Mock
    private AppointmentRepository appointmentRepository;

    @Nested
    class CreateAppointmentTest {
        @Test
        void shouldCreateAppointment() {
            // Arrange
            AppointmentEntity appointment = new AppointmentEntity();
            appointment.setIdapp(20);
            appointment.setPatientid(1);
            appointment.setMedicalrecordnumber("MRN123");
            appointment.setNationalid("NID456");
            appointment.setDoctor("Dr. Smith");
            appointment.setDate(new java.util.Date());
            appointment.setState(1);
            when(appointmentRepository.save(any(AppointmentEntity.class))).thenReturn(appointment);

            // Act
            AppointmentEntity result = appointmentService.createAppointment(appointment);

            // Assert
            assertNotNull(result);
            verify(appointmentRepository, times(1)).save(any(AppointmentEntity.class));
        }
    }

    @Nested
    class DeleteAppointmentTest {
        @Test
        void shouldDeleteAppointment() {
            // Arrange
            Integer appointmentId = 20;
            AppointmentEntity appointment = new AppointmentEntity();
            appointment.setIdapp(appointmentId);
            appointment.setState(1);
            when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(appointment));
            when(appointmentRepository.save(any(AppointmentEntity.class))).thenReturn(appointment);


            // Act
            AppointmentEntity result = appointmentService.deleteAppointment(appointmentId);

            // Assert
            assertEquals(0, result.getState()); //We do not delete the appointment, we just change its state to 0
            verify(appointmentRepository, times(1)).findById(appointmentId);
            verify(appointmentRepository, times(1)).save(appointment);
        }
    }

    @Test
    void testGetAllAppointments() {

    }

    @Nested
    class GetAppointmentByIdTests {
        @Test
        void shouldReturnAppointmentWhenIdExists() {
            // Arrange
            Integer appointmentId = 1;
            AppointmentEntity appointment = new AppointmentEntity();
            appointment.setIdapp(appointmentId);
            when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(appointment));

            // Act
            AppointmentEntity result = appointmentService.getAppointmentById(appointmentId);

            // Assert
            assertNotNull(result);
            assertEquals(appointmentId, result.getIdapp());
            verify(appointmentRepository, times(1)).findById(appointmentId);
        }

        @Test
        void shouldReturnNullWhenIdDoesNotExist() {
            // Arrange
            Integer appointmentId = 1;
            when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.empty());

            // Act
            AppointmentEntity result = appointmentService.getAppointmentById(appointmentId);

            // Assert
            assertNull(result);
            verify(appointmentRepository, times(1)).findById(appointmentId);
        }
    }

    @Nested
    class UpdateAppointmentTests {
        @Test
        void shouldUpdateAppointmentWhenIdExists() {
            // Arrange
            Integer appointmentId = 20;
            AppointmentEntity existingAppointment = new AppointmentEntity();
            existingAppointment.setIdapp(appointmentId);
            when(appointmentRepository.findById(appointmentId)).thenReturn(Optional.of(existingAppointment));

            AppointmentEntity updatedAppointment = new AppointmentEntity();
            updatedAppointment.setIdapp(appointmentId);

            when(appointmentRepository.save(any(AppointmentEntity.class))).thenReturn(updatedAppointment);

            // Act
            AppointmentEntity result = appointmentService.updateAppointment(appointmentId, updatedAppointment);

            // Assert
            assertNotNull(result);
            verify(appointmentRepository, times(1)).findById(appointmentId);
            verify(appointmentRepository, times(1)).save(any(AppointmentEntity.class));
        }

    }
}
