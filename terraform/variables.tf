
# Create Variables and call these Variables

variable "aws_region" {
    description  = "AWS region where resources will be provisioned"
    default      = "ap-south-1"
}

variable "ami_id" {
    description  = "AMI id for ec2 instance"
    default      = "ami-02254f23edf01d2b6"
}

variable "instance_type" {
    description  = "instance type for ec2 instance"
    default      = "m7i-flex.large"
}