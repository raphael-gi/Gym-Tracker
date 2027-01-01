use laravel::Enum;
use serde::{Deserialize, Serialize};

#[derive(Serialize, Deserialize, Enum, Clone, Debug)]
pub enum MuscleGroup {
    BACK,
    CHEST,
    LEGS,
    ARMS,
    SHOULDERS,
    CORE,
}
