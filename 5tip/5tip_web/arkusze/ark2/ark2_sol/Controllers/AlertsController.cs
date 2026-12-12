using ark2_sol.Models;
using Microsoft.AspNetCore.Mvc;

namespace ark2_sol.Controllers
{
    public class AlertsController : Controller
    {
        private SqlRepo _repo;
        public IndexViewModels VM { get; set; } = new();
        public AlertsController(IConfiguration configuration)
        {
            _repo = new SqlRepo(configuration);
        }
        // GET: HAlertsController
        [HttpGet]
        public ActionResult Index()
        {

            var list = _repo.GetPeople();
            ViewBag.peopleNull = _repo.GetNotNull();
            VM.People = list;
            VM.Status = "policjant";
            return View(VM);
        }
        [HttpPost]
        public ActionResult Index(IndexViewModels vm)
        {
            vm.People =  _repo.GetPeople(vm.Status);
            ViewBag.peopleNull = _repo.GetNotNull();
            if (vm.Alert != null)
            {
                _repo.InsertNewAlert(vm.Alert);
            }
            return View(vm);
        }

    }
}
