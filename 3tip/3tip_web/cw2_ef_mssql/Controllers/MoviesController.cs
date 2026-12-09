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

        [HttpGet]
        public IActionResult AddMovie()
        {
            return View();
        }
        [HttpPost]
        public IActionResult AddMovie(Movie movie)
        {
            if (ModelState.IsValid)
            {
                //dodawanie do bazy danych
                _db.Movies.Add(movie);
                _db.SaveChanges();
                //return RedirectToAction(nameof(List));
                return RedirectToAction("List");
            }
            return View(movie);
            
        }

        public IActionResult DeleteMovie(int id)
        {
            //szukanie filmu do usuniecia
            var movieToDelete = _db.Movies.FirstOrDefault((m) => m.Id == id);
            if (movieToDelete != null)
            {
                //sql delete from....
                _db.Movies.Remove(movieToDelete);
                //wykonanie operacji na bazie
                _db.SaveChanges();
            } 
            //_db.Movies.Remove()
            return RedirectToAction(nameof(List));
        }
    }
}
