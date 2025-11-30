package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.DsHeroComponentBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MarkdownView;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeroComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0017\u001a\u00020\u000fH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ui/HeroComponent;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/DsHeroComponentBinding;", "setBGRes", "", "res", "setImageRes", "setTitle", "title", "", "setMarkdown", "markdown", "checkTexts", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class HeroComponent extends FrameLayout {
    public static final int $stable = 8;
    private final DsHeroComponentBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroComponent(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        DsHeroComponentBinding inflate = DsHeroComponentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        DsHeroComponentBinding inflate = DsHeroComponentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeroComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        DsHeroComponentBinding inflate = DsHeroComponentBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void setBGRes(int res) {
        this.binding.heroComponentRoot.setBackgroundResource(res);
    }

    public final void setImageRes(int res) {
        ImageView heroComponentImage = this.binding.heroComponentImage;
        Intrinsics.checkNotNullExpressionValue(heroComponentImage, "heroComponentImage");
        isNotAttached.setImageResourceAndHideIfEmpty(heroComponentImage, res);
    }

    public final void setTitle(CharSequence title) {
        TextView heroComponentTitle = this.binding.heroComponentTitle;
        Intrinsics.checkNotNullExpressionValue(heroComponentTitle, "heroComponentTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(heroComponentTitle, title);
        checkTexts();
    }

    public final void setMarkdown(CharSequence markdown) {
        MarkdownView heroComponentMarkdown = this.binding.heroComponentMarkdown;
        Intrinsics.checkNotNullExpressionValue(heroComponentMarkdown, "heroComponentMarkdown");
        DSExtensionsKt.setTextAndHideIfEmpty(heroComponentMarkdown, markdown);
        checkTexts();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void checkTexts() {
        boolean z;
        LinearLayoutCompat heroComponentTexts = this.binding.heroComponentTexts;
        Intrinsics.checkNotNullExpressionValue(heroComponentTexts, "heroComponentTexts");
        LinearLayoutCompat linearLayoutCompat = heroComponentTexts;
        CharSequence text = this.binding.heroComponentTitle.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0) {
            MarkdownView heroComponentMarkdown = this.binding.heroComponentMarkdown;
            Intrinsics.checkNotNullExpressionValue(heroComponentMarkdown, "heroComponentMarkdown");
            if (heroComponentMarkdown.getChildCount() == 0) {
                z = false;
                linearLayoutCompat.setVisibility(z ? 0 : 8);
            }
        }
        z = true;
        linearLayoutCompat.setVisibility(z ? 0 : 8);
    }
}
