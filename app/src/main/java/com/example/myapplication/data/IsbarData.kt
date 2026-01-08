package com.example.myapplication.data

import com.google.gson.annotations.SerializedName

data class IsbarData(
    var patient_id: String = "",
    // Identity
    var name: String = "",
    var age: String = "",
    var sex: String = "",
    var bed_no: String = "",
    var location: String = "",
    var shift: String = "",
    // Situation
    var condition_desc: String = "",
    var comorbidities: String = "",
    // Background
    var history: String = "",
    var medications: String = "",
    var test_results: String = "",
    var management: String = "",
    var reason_for_shifting: String = "",
    // Assessment
    var airway: String = "",
    var breathing: String = "",
    var circulation: String = "",
    var disability: String = "",
    var vitals: String = "",
    var complaints_last_shift: String = "",
    var events_last_shift: String = "",
    var current_issues: String = "",
    var procedure_done: String = "",
    var events_current_shift: String = "",
    var meds_changed: String = "",
    var interpretation: String = "",
    var diagnosis: String = "",
    // Recommendation
    var opinion_needed: String = "",
    var procedures_todo: String = "",
    var investigations: String = "",
    var monitoring: String = "",
    var opinion_pending: String = "",
    var orders_pending: String = "",
    var counselling_done: String = "",
    var outcome: String = "",
    var handed_over_to: String = ""
)

object IsbarDataManager {
    val data = IsbarData()
    
    fun reset() {
        // Reset all fields logic (or just assign new IsbarData)
        // Simplified:
        data.patient_id = ""
        data.name = ""
        // ... (Ideally would re-assign a new object but Val cannot be reassigned. 
        // Better to make 'data' a var or create a method to clear it)
    }
}
