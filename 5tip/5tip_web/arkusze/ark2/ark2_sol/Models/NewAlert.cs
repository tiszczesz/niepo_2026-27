using System;

namespace ark2_sol.Models;

public class NewAlert
{
    public int Id { get; set; }
    public DateOnly Date { get; set; }
    public int PersonelId { get; set; }
    public int VehicleId { get; set; }

}
