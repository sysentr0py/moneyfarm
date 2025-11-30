package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioViewHolderUtils.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioViewHolderUtils;", "", "<init>", "()V", "createPlaceholderView", "Landroid/view/View;", "title", "", "linkTitle", "parent", "Landroid/view/ViewGroup;", "onClickListener", "Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioViewHolderUtils {
    public static final int $stable = 0;
    public static final PortfolioViewHolderUtils INSTANCE = new PortfolioViewHolderUtils();

    private PortfolioViewHolderUtils() {
    }

    public final View createPlaceholderView(String title, String linkTitle, ViewGroup parent, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(linkTitle, "linkTitle");
        Intrinsics.checkNotNullParameter(parent, "parent");
        CardView cardView = new CardView(parent.getContext());
        cardView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        cardView.setCardElevation(0.0f);
        LinearLayout linearLayout = new LinearLayout(cardView.getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = linearLayout;
        isNotAttached.setupPadding$default(linearLayout2, null, Integer.valueOf(R.dimen.CommonMargin24), null, Integer.valueOf(R.dimen.CommonMargin24), 5, null);
        TextView textView = new TextView(cardView.getContext());
        textView.setId(R.id.abs_portfolio_expandable_empty_placeholder_title);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setGravity(17);
        textView.setText(title);
        DSExtensionsKt.setTextStyle(textView, Integer.valueOf(com.moneyfarm.designSystem.R.style.Body2));
        linearLayout.addView(textView);
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
        buttonSimple.setId(R.id.abs_portfolio_expandable_empty_placeholder_cta);
        buttonSimple.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setGravity(17);
        ButtonSimple.setText$default(buttonSimple, linkTitle, false, 2, null);
        buttonSimple.setStyle(ButtonSimple.Style.Link.INSTANCE);
        buttonSimple.setOnClickListener(onClickListener);
        linearLayout.addView(buttonSimple);
        cardView.addView(linearLayout2);
        CardView cardView2 = cardView;
        isNotAttached.setupMargins$default(cardView2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        DSExtensionsKt.setCardBackgroundColorRes(cardView, com.moneyfarm.designSystem.R.color.SpaceSurfaceRegular);
        cardView.setBackgroundResource(R.drawable.card_slice_single);
        cardView.setForeground(ContextCompat.getDrawable(cardView.getContext(), R.drawable.card_slice_single_foreground));
        return cardView2;
    }
}
