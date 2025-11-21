package com.example.busschedule.data

import kotlinx.coroutines.flow.Flow

class BusScheduleRepository(private val dao: BusScheduleDao) {

    fun getAllSchedules(): Flow<List<BusSchedule>> = dao.getAll()

    fun getSchedulesForStop(stopName: String): Flow<List<BusSchedule>> =
        dao.getByStopName(stopName)
}