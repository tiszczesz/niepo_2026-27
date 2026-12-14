using System;
using MySql.Data.MySqlClient;

namespace ark2_sol.Models;

public class SqlRepo
{
    private string? connString;
    public SqlRepo(IConfiguration configuration)
    {
        connString = configuration.GetConnectionString("mysql");
    }
    public List<Person> GetPeople(string status = "policjant")
    {
        using MySqlConnection conn = new MySqlConnection(connString);
        using MySqlCommand command = conn.CreateCommand();
        command.CommandText = @"
            SELECT * FROM personel WHERE status = @status;";
        command.Parameters.AddWithValue("@status", status);
        conn.Open();
        using MySqlDataReader reader = command.ExecuteReader();
        var people = new List<Person>();
        while (reader.Read())
        {
            Person person = new Person()
            {
                Id = reader.GetInt32("id"),
                FirstName = reader.GetString("imie"),
                LastName = reader.GetString("nazwisko"),
                Status = reader.GetString("status"),
            };
            people.Add(person);
        }
        conn.Close();
        return people;
    }
    public List<Person> GetNotNull()
    {
        using MySqlConnection conn = new MySqlConnection(connString);
        using MySqlCommand command = conn.CreateCommand();
        command.CommandText = @"SELECT personel.id, personel.nazwisko FROM personel LEFT JOIN rejestr ON personel.id = rejestr.id_personel WHERE id_personel IS NULL;";
        conn.Open();
        using MySqlDataReader reader = command.ExecuteReader();
        var people = new List<Person>();
        while (reader.Read())
        {
            Person person = new Person()
            {
                Id = reader.GetInt32("id"),
                LastName = reader.GetString("nazwisko"),
            };
            people.Add(person);
        }
        conn.Close();
        return people;
    }
    public void InsertNewAlert(NewAlert alert)
    {
        using MySqlConnection conn = new MySqlConnection(connString);
        using MySqlCommand command = conn.CreateCommand();
        conn.Open();
        command.CommandText = "INSERT INTO rejestr (data, id_personel, id_pojazd) VALUES (@date, @personelId, @vehicleId);";
        command.Parameters.AddWithValue("@date", DateTime.Now);
        command.Parameters.AddWithValue("@personelId", alert.PersonelId);
        command.Parameters.AddWithValue("@vehicleId", 14);
        command.ExecuteNonQuery();
        conn.Close();
    }
}
