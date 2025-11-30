package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemMarkdownAssetsFragment.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemMarkdownAssetsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "assets", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemMarkdownAssetsFragment extends Fragment {
    public static final int $stable = 8;
    private final String assets = "1599214754-onboarding-welcome-screen.svg\n\n![1599214754-onboarding-welcome-screen.svg](assets-cdn:1599214754-onboarding-welcome-screen.svg)\n\n1593591041-IT-OutOfMarket.svg\n\n![1593591041-IT-OutOfMarket.svg](assets-cdn:1593591041-IT-OutOfMarket.svg)\n\n1594140346-IT-Performance.svg\n\n![1594140346-IT-Performance.svg](assets-cdn:1594140346-IT-Performance.svg)\n\n1600424211-recurringInvestment-story1-illustration.svg\n\n![1600424211-recurringInvestment-story1-illustration.svg](assets-cdn:1600424211-recurringInvestment-story1-illustration.svg)\n\n1594377248-recurringInvestment-story1-illustration.svg\n\n![1594377248-recurringInvestment-story1-illustration.svg](assets-cdn:1594377248-recurringInvestment-story1-illustration.svg)\n\n1600420850-recurringInvestment-story3-illustration.svg\n\n![1600420850-recurringInvestment-story3-illustration.svg](assets-cdn:1600420850-recurringInvestment-story3-illustration.svg)\n\n1600424219-recurringInvestment-story4-illustration.svg\n\n![1600424219-recurringInvestment-story4-illustration.svg](assets-cdn:1600424219-recurringInvestment-story4-illustration.svg)\n\n1600420860-recurringInvestment-story5-illustration.svg\n\n![1600420860-recurringInvestment-story5-illustration.svg](assets-cdn:1600420860-recurringInvestment-story5-illustration.svg)\n\n1608566167-IT-monthly_cost.svg\n\n![1608566167-IT-monthly_cost.svg](assets-cdn:1608566167-IT-monthly_cost.svg)\n\n1608107356-GB-portfolios_chart.svg\n\n![1608107356-GB-portfolios_chart.svg](assets-cdn:1608107356-GB-portfolios_chart.svg)\n\n1608107339-IT-portfolios_chart.svg\n\n![1608107339-IT-portfolios_chart.svg](assets-cdn:1608107339-IT-portfolios_chart.svg)\n\n1608220361-GB-steps.svg\n\n![1608220361-GB-steps.svg](assets-cdn:1608220361-GB-steps.svg)\n\n1650546783-GB-monthly_cost_2022.svg\n\n![1650546783-GB-monthly_cost_2022.svg](assets-cdn:1650546783-GB-monthly_cost_2022.svg)\n\n1608220346-IT-steps.svg\n\n![1608220346-IT-steps.svg](assets-cdn:1608220346-IT-steps.svg)\n\n1591284834-direct-debit-logo.svg\n\n![1591284834-direct-debit-logo.svg](assets-cdn:1591284834-direct-debit-logo.svg)\n\n1588064182-chart_3@4x.png\n\n![1588064182-chart_3@4x.png](assets-cdn:1588064182-chart_3@4x.png)\n\n1588089763-chart_2@4x.png\n\n![1588089763-chart_2@4x.png](assets-cdn:1588089763-chart_2@4x.png)\n\n1588089748-chart_1@4x.png\n\n![1588089748-chart_1@4x.png](assets-cdn:1588089748-chart_1@4x.png)\n\n1599226892-onboarding-welcome-screen.png\n\n![1599226892-onboarding-welcome-screen.png](assets-cdn:1599226892-onboarding-welcome-screen.png)\n\n";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemMarkdownAssets;
        ScrollView scrollView = new ScrollView(container.getContext());
        Context context = scrollView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MarkdownView markdownView = new MarkdownView(context, null, 2, null);
        MarkdownView markdownView2 = markdownView;
        isNotAttached.setupPadding(markdownView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        MarkdownView.setText$default(markdownView, this.assets, null, null, 6, null);
        scrollView.addView(markdownView2);
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, scrollView);
    }
}
