package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentInfoboxEntryBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.PrivateTextView;
import com.moneyfarm.ds.utils.ViewExtensionsKt;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoBoxEntry.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0015\u001a\u00020\r2\b\b\u0001\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0017\u001a\u00020\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/InfoBoxEntry;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentInfoboxEntryBinding;", "setLabel", "", "txt", "", "sensitive", "", "setLabelColor", "colorRes", "setValue", "setValueColor", "setMarkdown", "setInfo", UrlHandler.ACTION, "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class InfoBoxEntry extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentInfoboxEntryBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoBoxEntry(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoBoxEntry(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoBoxEntry(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentInfoboxEntryBinding inflate = UiComponentInfoboxEntryBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setLabel(null, false);
        setValue(null);
        setMarkdown(null);
    }

    public /* synthetic */ InfoBoxEntry(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void setLabel$default(InfoBoxEntry infoBoxEntry, CharSequence charSequence, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        infoBoxEntry.setLabel(charSequence, z);
    }

    public final void setLabel(CharSequence txt, boolean sensitive) {
        PrivateTextView privateTextView = this.binding.infoboxEntryLabel;
        Intrinsics.checkNotNull(privateTextView);
        ViewExtensionsKt.setIsSensitive(privateTextView, sensitive);
        DSExtensionsKt.setTextAndHideIfEmpty(privateTextView, txt);
    }

    public final void setLabelColor(int colorRes) {
        PrivateTextView infoboxEntryLabel = this.binding.infoboxEntryLabel;
        Intrinsics.checkNotNullExpressionValue(infoboxEntryLabel, "infoboxEntryLabel");
        DSExtensionsKt.setTextColorRes(infoboxEntryLabel, colorRes);
    }

    public final void setValue(CharSequence txt) {
        TextView infoboxEntryValue = this.binding.infoboxEntryValue;
        Intrinsics.checkNotNullExpressionValue(infoboxEntryValue, "infoboxEntryValue");
        DSExtensionsKt.setTextAndHideIfEmpty(infoboxEntryValue, txt);
    }

    public final void setValueColor(int colorRes) {
        TextView infoboxEntryValue = this.binding.infoboxEntryValue;
        Intrinsics.checkNotNullExpressionValue(infoboxEntryValue, "infoboxEntryValue");
        DSExtensionsKt.setTextColorRes(infoboxEntryValue, colorRes);
    }

    public final void setMarkdown(CharSequence txt) {
        MarkdownView infoboxEntryMarkdown = this.binding.infoboxEntryMarkdown;
        Intrinsics.checkNotNullExpressionValue(infoboxEntryMarkdown, "infoboxEntryMarkdown");
        DSExtensionsKt.setTextAndHideIfEmpty(infoboxEntryMarkdown, txt);
    }

    public final void setInfo(final Function0<Unit> action) {
        if (action == null) {
            this.binding.infoboxEntryValue.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.binding.infoboxEntryValue.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, R.color.TextLabelLight), (Drawable) null);
        }
        if (action != null) {
            this.binding.rootLayout.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.InfoBoxEntry$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        }
    }
}
