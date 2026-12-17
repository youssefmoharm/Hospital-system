class PatientBST {

    private class Node {
        Patient patient;
        Node left, right;

        Node(Patient patient) {
            this.patient = patient;
        }
    }

    private Node root;

    // Add a new patient to the BST
    public void addPatient(Patient patient) {
        root = addRecursive(root, patient);
    }

    private Node addRecursive(Node current, Patient patient) {
        if (current == null) {
            return new Node(patient);
        }// method recursive

        if (patient.getPatientID() < current.patient.getPatientID()) {
            current.left = addRecursive(current.left, patient);
        } else if (patient.getPatientID() > current.patient.getPatientID()) {
            current.right = addRecursive(current.right, patient);
        }

        return current;
    }

    // Search for a patient by ID
    public Patient searchPatient(int patientID) {
        return searchRecursive(root, patientID);
    }

    private Patient searchRecursive(Node current, int patientID) {
        if (current == null) {
            return null;
        }

        if (patientID == current.patient.getPatientID()) {
            return current.patient;
        }
        if (patientID<current.patient.getPatientID()) {
            return searchRecursive(current.left, patientID);
        }
        else {
            return searchRecursive(current.right, patientID);

        }




    }
    public int getSize() {
        return getSizeRecursive(root);
    }

    private int getSizeRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + getSizeRecursive(node.left) + getSizeRecursive(node.right);
    }


    // In-order traversal to display all patients
    public void displayPatients() {
        inOrderTraversal(root);
    }

    private void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.println(node.patient);
            inOrderTraversal(node.right);
        }
    }
}
