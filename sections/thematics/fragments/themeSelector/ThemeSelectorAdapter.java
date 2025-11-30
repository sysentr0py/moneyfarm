package com.moneyfarm.sections.thematics.fragments.themeSelector;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.sections.thematics.models.UIThemeDetailed;
import com.moneyfarm.ui.SelectionOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeSelectorAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorViewHolder;", "<init>", "()V", "themes", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/models/UIThemeDetailed;", "Lkotlin/collections/ArrayList;", "updateThemes", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeSelectorAdapter extends RecyclerView.Adapter<ThemeSelectorViewHolder> {
    public static final int $stable = 8;
    private final ArrayList<UIThemeDetailed> themes = new ArrayList<>();

    public final void updateThemes(List<UIThemeDetailed> themes) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        ArrayList<UIThemeDetailed> arrayList = this.themes;
        arrayList.clear();
        arrayList.addAll(themes);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ThemeSelectorViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ThemeSelectorViewHolder(new SelectionOption(context, null, 0, 6, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ThemeSelectorViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        UIThemeDetailed uIThemeDetailed = this.themes.get(position);
        Intrinsics.checkNotNullExpressionValue(uIThemeDetailed, "get(...)");
        holder.bind(uIThemeDetailed);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.themes.size();
    }
}
