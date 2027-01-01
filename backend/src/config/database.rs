use laravel::config::database::{ConnectionConfig, Database};

use laravel::config::{self, Env};

#[config::section]
fn database(env: &Env) -> Database {
    let mut database = Database::from_env(env);

    let postgres = ConnectionConfig::new(env.require::<String>("DATABASE_URL"));

    database.add_connection("postgres", postgres);

    database
}
