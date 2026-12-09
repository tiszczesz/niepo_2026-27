using System;
using System.Collections.Generic;
using System.Text;
using System.IO;

namespace cw2_obrazki.Models
{
    class ImagesRepo
    {
        private string dirPath = Path.Combine(AppContext.BaseDirectory, "Images");
        public List<string> FileNamesList { get; set; }
        public ImagesRepo()
        {
            FileNamesList = new List<string>();
            foreach (string filePath in Directory.GetFiles(dirPath, "*.jpg"))
            {
                FileNamesList.Add(Path.GetFileName(filePath));
            }

        }
    }
}
