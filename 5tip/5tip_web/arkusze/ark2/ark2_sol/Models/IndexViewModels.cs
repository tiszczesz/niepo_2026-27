using System;

namespace ark2_sol.Models;

public class IndexViewModels
{
    public string Status { get; set; }
    public List<Person>? People { get; set; }
    public NewAlert? Alert { get; set; } = null;
}
