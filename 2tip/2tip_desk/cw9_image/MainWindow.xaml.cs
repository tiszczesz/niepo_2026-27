using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;

namespace cw9_image
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
            Uri img = new Uri("/Images/k2.jpg", UriKind.Relative);
            im2.Source = new BitmapImage(img);
            im2.Width = 200;
        }

        private void NewWindow(object sender, RoutedEventArgs e)
        {
            new Secondwindow().ShowDialog();
        }
    }
}