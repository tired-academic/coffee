//! Entities and their derivatives.
//! 
//! All entities, players included, are all based from and derived from
//! this one Entity struct.
//! 

use uuid::Uuid;

pub type EntityId = Uuid;

pub struct Entity {
    id: EntityId,
}