import java.util.*

data class Patient(val id: Int, val name: String, val age: Int)
data class Doctor(val id: Int, val name: String, val specialization: String)
data class Appointment(val patient: Patient, val doctor: Doctor, val date: String)

class HospitalManagementSystem {

    private val patients = mutableListOf<Patient>()
    private val doctors = mutableListOf<Doctor>()
    private val appointments = mutableListOf<Appointment>()

    fun addPatient() {
        val scanner = Scanner(System.`in`)
        print("Enter Patient ID: ")
        val id = scanner.nextInt()
        scanner.nextLine()

        print("Enter Patient Name: ")
        val name = scanner.nextLine()

        print("Enter Patient Age: ")
        val age = scanner.nextInt()

        patients.add(Patient(id, name, age))
        println("Patient added successfully!")
    }

    fun addDoctor() {
        val scanner = Scanner(System.`in`)
        print("Enter Doctor ID: ")
        val id = scanner.nextInt()
        scanner.nextLine()

        print("Enter Doctor Name: ")
        val name = scanner.nextLine()

        print("Enter Specialization: ")
        val specialization = scanner.nextLine()

        doctors.add(Doctor(id, name, specialization))
        println("Doctor added successfully!")
    }

    fun bookAppointment() {
        val scanner = Scanner(System.`in`)

        print("Enter Patient ID: ")
        val pId = scanner.nextInt()
        val patient = patients.find { it.id == pId }

        if (patient == null) {
            println("Patient not found!")
            return
        }

        print("Enter Doctor ID: ")
        val dId = scanner.nextInt()
        scanner.nextLine()
        val doctor = doctors.find { it.id == dId }

        if (doctor == null) {
            println("Doctor not found!")
            return
        }

        print("Enter Appointment Date: ")
        val date = scanner.nextLine()

        appointments.add(Appointment(patient, doctor, date))
        println("Appointment booked successfully!")
    }

    fun viewPatients() {
        println("\n--- Patient List ---")
        patients.forEach { println(it) }
    }

    fun viewDoctors() {
        println("\n--- Doctor List ---")
        doctors.forEach { println(it) }
    }

    fun viewAppointments() {
        println("\n--- Appointment List ---")
        appointments.forEach {
            println("Patient: ${it.patient.name}, Doctor: ${it.doctor.name}, Date: ${it.date}")
        }
    }
}

fun main() {
    val system = HospitalManagementSystem()
    val scanner = Scanner(System.`in`)

    while (true) {
        println("\n--- Hospital Management System ---")
        println("1. Add Patient")
        println("2. Add Doctor")
        println("3. Book Appointment")
        println("4. View Patients")
        println("5. View Doctors")
        println("6. View Appointments")
        println("7. Exit")
        print("Choose option: ")

        when (scanner.nextInt()) {
            1 -> system.addPatient()
            2 -> system.addDoctor()
            3 -> system.bookAppointment()
            4 -> system.viewPatients()
            5 -> system.viewDoctors()
            6 -> system.viewAppointments()
            7 -> {
                println("Exiting...")
                break
            }
            else -> println("Invalid choice!")
        }
    }
}