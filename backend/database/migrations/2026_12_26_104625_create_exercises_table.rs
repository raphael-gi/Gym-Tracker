use laravel::db::Transaction;

pub async fn migrate(tx: &mut Transaction<'_>) -> laravel::Result<()> {
    tx.schema()
        .create("exercises", |table| {
            table.id();
            table.string("name");
            table.string("description").nullable();
            table.string("muscle_group");
            table.string("equipment");
        })
        .await
}
