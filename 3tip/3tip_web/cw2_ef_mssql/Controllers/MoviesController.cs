using cw2_ef_mssql.Models;
using Microsoft.AspNetCore.Mvc;

namespace cw2_ef_mssql.Controllers
{
    public class MoviesController : Controller
    {
        private DbContextMovies _db;

        public MoviesController(DbContextMovies db)
        {
            _db = db;
        }
        public IActionResult List()
        {
            List<Movie> movies = _db.Movies.ToList();//Select * from Movies
            return View(movies);
        }
    }
}
