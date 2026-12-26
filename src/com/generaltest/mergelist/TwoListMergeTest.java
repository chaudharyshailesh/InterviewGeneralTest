package com.generaltest.mergelist;

import com.generaltest.mergelist.MergeTwoListNode.ListNode;

public class TwoListMergeTest {

	public static void main(String[] args) {
		MergeTwoListNode mergeTwoListNode = new MergeTwoListNode();
		ListNode l1 = mergeTwoListNode.new ListNode(3); 
		ListNode l2 = mergeTwoListNode.new ListNode(2,l1); 
		ListNode list1 = mergeTwoListNode.new ListNode(1, l2); 
		ListNode ll1 = mergeTwoListNode.new ListNode(3); 
		ListNode ll2 = mergeTwoListNode.new ListNode(2,ll1); 
		ListNode list2 = mergeTwoListNode.new ListNode(1, ll2); 
	
		ListNode list = mergeTwoListNode.mergeTwoLists(list1, list2);
		
	}
}
