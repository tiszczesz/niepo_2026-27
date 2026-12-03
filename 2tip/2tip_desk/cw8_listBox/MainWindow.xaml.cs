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

namespace cw8_listBox
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        public List<string> ContactsInit { get; set; }
        public MainWindow()
        {
            InitializeComponent();
            ContactsInit = new List<string>
            {
                "John Doe",
                "Jane Smith",
                "Alice Johnson",
                "Bob Brown"
            };
            // Set the selection mode of the ListBox to single selection
            lbContacts.SelectionMode = SelectionMode.Single;
            //lbContacts.ItemsSource = ContactsInit;
            foreach (string s in ContactsInit)
            {
                lbContacts.Items.Add(s);
            }
            
        }

        private void BtnAddContact(object sender, RoutedEventArgs e)
        {
            string newContact = tbAddContact.Text.Trim();
            if (newContact.Length > 0)
            {
                // Add the new contact to the list
                lbContacts.Items.Add(newContact);
                // Clear the text box
                tbAddContact.Clear();
            }
        }

        private void BtnClearAll(object sender, RoutedEventArgs e)
        {
            lbContacts.Items.Clear();
        }

        private void BtnRemoveOne(object sender, RoutedEventArgs e)
        {
            if (lbContacts.SelectedItems.Count > 0)
            {
                // Remove the selected contact from the list
                lbContacts.Items.RemoveAt(lbContacts.SelectedIndex);
                
            }
        }
    }
}