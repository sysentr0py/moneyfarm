package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentTimelineContentItemBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineContentItem.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u0010\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001c\u001a\u00020\u0017J \u0010\u001d\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001fR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/TimelineContentItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentTimelineContentItemBinding;", "alignBullet", "", "getBullet", "Landroid/view/View;", "setBulletSelected", "selected", "", "setHeader", "txt", "", "getHeader", "setTitle", "getTitle", "setSubtitle", "getSubtitle", "setCta", "callback", "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TimelineContentItem extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentTimelineContentItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContentItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentItemBinding inflate = UiComponentTimelineContentItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContentItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentItemBinding inflate = UiComponentTimelineContentItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineContentItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentTimelineContentItemBinding inflate = UiComponentTimelineContentItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    private final void alignBullet() {
        int lineHeight;
        ViewGroup.LayoutParams layoutParams = this.binding.bullet.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (this.binding.header.getVisibility() == 0) {
            lineHeight = (this.binding.header.getLineHeight() - marginLayoutParams.height) / 2;
        } else if (this.binding.title.getVisibility() == 0) {
            lineHeight = (this.binding.title.getLineHeight() - marginLayoutParams.height) / 2;
        } else if (this.binding.subtitle.getVisibility() == 0) {
            lineHeight = (this.binding.subtitle.getLineHeight() - marginLayoutParams.height) / 2;
        } else {
            lineHeight = this.binding.cta.getVisibility() == 0 ? (this.binding.cta.getLineHeight() - marginLayoutParams.height) / 2 : 0;
        }
        marginLayoutParams.topMargin = lineHeight;
        this.binding.bullet.setLayoutParams(marginLayoutParams);
    }

    public final View getBullet() {
        ImageView bullet = this.binding.bullet;
        Intrinsics.checkNotNullExpressionValue(bullet, "bullet");
        return bullet;
    }

    public final void setBulletSelected(boolean selected) {
        ImageView imageView = this.binding.bullet;
        Context context = this.binding.bullet.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, selected ? R.color.InterfaceNeutralStrong : R.color.InterfaceNeutralRegular));
    }

    public final void setHeader(CharSequence txt) {
        TextView header = this.binding.header;
        Intrinsics.checkNotNullExpressionValue(header, "header");
        DSExtensionsKt.setTextAndHideIfEmpty(header, txt);
        alignBullet();
    }

    public final CharSequence getHeader() {
        CharSequence text = this.binding.header.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final void setTitle(CharSequence txt) {
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextAndHideIfEmpty(title, txt);
        alignBullet();
    }

    public final CharSequence getTitle() {
        CharSequence text = this.binding.title.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final void setSubtitle(CharSequence txt) {
        TextView subtitle = this.binding.subtitle;
        Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subtitle, txt);
        alignBullet();
    }

    public final CharSequence getSubtitle() {
        CharSequence text = this.binding.subtitle.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final void setCta(CharSequence txt, final Function0<Unit> callback) {
        LinkSimple cta = this.binding.cta;
        Intrinsics.checkNotNullExpressionValue(cta, "cta");
        DSExtensionsKt.setTextAndHideIfEmpty(cta, txt);
        this.binding.cta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.TimelineContentItem$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimelineContentItem.setCta$lambda$0(Function0.this, view);
            }
        });
        alignBullet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCta$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
