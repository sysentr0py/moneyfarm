package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.SelectionDetailedViewContent;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsAbsDesignSystemFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0014\u0010\"\u001a\u00020\t*\u00020\u000b2\u0006\u0010#\u001a\u00020$H\u0004J\u0014\u0010%\u001a\u00020\t*\u00020\u000b2\u0006\u0010&\u001a\u00020\u001bH\u0004R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0016\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u0018\u001a\u00020\r8\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "contentPaddingHorizontalRes", "", "getContentPaddingHorizontalRes", "()I", "contentPaddingTopRes", "getContentPaddingTopRes", "contentPaddingBottomRes", "getContentPaddingBottomRes", "titlePaddingHorizontalRes", "getTitlePaddingHorizontalRes", "titlePaddingTopRes", "getTitlePaddingTopRes", "titlePaddingBottomRes", "getTitlePaddingBottomRes", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "addTitle", "title", "", "addContent", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class DevOptsAbsDesignSystemFragment extends Fragment {
    public static final int $stable = 8;
    private final int contentPaddingHorizontalRes = R.dimen.CommonMargin16;
    private final int contentPaddingTopRes = R.dimen.CommonMargin0;
    private final int contentPaddingBottomRes = R.dimen.CommonMargin16;
    private final int titlePaddingHorizontalRes = R.dimen.CommonMargin0;
    private final int titlePaddingTopRes = R.dimen.CommonMargin32;
    private final int titlePaddingBottomRes = R.dimen.CommonMargin16;

    public abstract DeveloperOptionsActivity.Mode getMode();

    public abstract void setup(LinearLayout parent);

    public int getContentPaddingHorizontalRes() {
        return this.contentPaddingHorizontalRes;
    }

    public int getContentPaddingTopRes() {
        return this.contentPaddingTopRes;
    }

    public int getContentPaddingBottomRes() {
        return this.contentPaddingBottomRes;
    }

    public int getTitlePaddingHorizontalRes() {
        return this.titlePaddingHorizontalRes;
    }

    public int getTitlePaddingTopRes() {
        return this.titlePaddingTopRes;
    }

    public int getTitlePaddingBottomRes() {
        return this.titlePaddingBottomRes;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = getMode();
        ScrollView scrollView = new ScrollView(container.getContext());
        LinearLayout linearLayout = new LinearLayout(scrollView.getContext());
        LinearLayout linearLayout2 = linearLayout;
        isNotAttached.setupPadding(linearLayout2, Integer.valueOf(getContentPaddingHorizontalRes()), Integer.valueOf(getContentPaddingTopRes()), Integer.valueOf(getContentPaddingHorizontalRes()), Integer.valueOf(getContentPaddingBottomRes()));
        linearLayout.setOrientation(1);
        setup(linearLayout);
        scrollView.addView(linearLayout2);
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, scrollView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addTitle(LinearLayout linearLayout, String title) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SelectionDetailedViewContent selectionDetailedViewContent = new SelectionDetailedViewContent(context, null, 0, 6, null);
        SelectionDetailedViewContent selectionDetailedViewContent2 = selectionDetailedViewContent;
        isNotAttached.setupPadding(selectionDetailedViewContent2, Integer.valueOf(getTitlePaddingHorizontalRes()), Integer.valueOf(getTitlePaddingTopRes()), Integer.valueOf(getTitlePaddingHorizontalRes()), Integer.valueOf(getTitlePaddingBottomRes()));
        SelectionDetailedViewContent.setHeader$default(selectionDetailedViewContent, title, false, 2, null);
        linearLayout.addView(selectionDetailedViewContent2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addContent(LinearLayout linearLayout, View view) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        linearLayout.addView(view);
    }
}
