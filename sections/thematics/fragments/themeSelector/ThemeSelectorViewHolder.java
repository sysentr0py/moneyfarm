package com.moneyfarm.sections.thematics.fragments.themeSelector;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.models.UIThemeDetailed;
import com.moneyfarm.ui.SelectionOption;
import com.moneyfarm.ui.TagView;
import defpackage.TYPE_HEADER;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeSelectorAdapter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/themeSelector/ThemeSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "theme", "Lcom/moneyfarm/sections/thematics/models/UIThemeDetailed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeSelectorViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeSelectorViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        TYPE_HEADER.setRecyclerViewLayoutParams(view);
    }

    public final void bind(UIThemeDetailed theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionOption");
        SelectionOption selectionOption = (SelectionOption) view;
        String title = theme.getTitle();
        int illustration = theme.getIllustration();
        selectionOption.setupComponent(title, (r15 & 2) != 0 ? SelectionOption.CheckboxState.UNCHECKED : theme.getIsChecked() ? SelectionOption.CheckboxState.CHECKED : SelectionOption.CheckboxState.UNCHECKED, (r15 & 4) != 0 ? null : null, (r15 & 8) != 0 ? null : theme.getIsESG() ? new SelectionOption.Badge(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17360getThematicsBadgeEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Esg.INSTANCE) : null, (r15 & 16) != 0 ? null : Integer.valueOf(illustration), (r15 & 32) != 0 ? null : theme.getOnCardClickListener(), (r15 & 64) != 0 ? null : new SelectionOption.Action(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17357getThematicsActionsLearnMoreJxLJQgU(), new MfSParam[0]), theme.getOnLearnMoreClickListener()));
    }
}
