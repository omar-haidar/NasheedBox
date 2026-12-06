package io.github.omar.nasheedbox.ui.main

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class PagesAdapter : FragmentStateAdapter {

    private val pages: MutableList<PageModel> = mutableListOf()

    constructor(fragment: Fragment) : super(fragment)

    constructor(fragment: Fragment, pages: MutableList<PageModel>) : super(fragment) {
        this.pages.addAll(pages)
    }

    override fun createFragment(position: Int): Fragment {
        return pages[position].fragment
    }

    override fun getItemCount(): Int {
        return pages.size
    }
    fun getPageModel(index:Int): PageModel{
        return pages.get(index)
    }

    fun addPage(model: PageModel): Boolean {
        if (pages.contains(model)) {
            return false
        } else {
            val position = pages.size
            pages.add(model)
            notifyItemInserted(position)
            return true
        }
    }

    fun removePage(model: PageModel) {
        val position = pages.indexOf(model)
        if (position >= 0) {
            pages.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    override fun getItemId(position: Int): Long {
        return pages[position].hashCode().toLong()
    }

    override fun containsItem(itemId: Long): Boolean {
        return pages.any { it.hashCode().toLong() == itemId }
    }

    data class PageModel(val title: String, val fragment: Fragment)
}
