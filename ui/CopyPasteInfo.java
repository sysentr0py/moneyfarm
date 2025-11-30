package com.moneyfarm.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentCopyPasteInfoBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import defpackage.isNotAttached;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CopyPasteInfo.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/CopyPasteInfo;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentCopyPasteInfoBinding;", "mCopied", "", "setLabel", "", "label", "", "setValue", "value", "setAction", "onClickListener", "Landroid/view/View$OnClickListener;", "toggleCopyIcon", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CopyPasteInfo extends FrameLayout {
    public static final String VALUE_LABEL = "VALUE";
    private final UiComponentCopyPasteInfoBinding binding;
    private boolean mCopied;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyPasteInfo(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentCopyPasteInfoBinding inflate = UiComponentCopyPasteInfoBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ImageView imageView = inflate.imageViewCopy;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("copy-01");
        Context context2 = inflate.imageViewCopy.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context2, 16, 0, R.color.AccentBasePrimaryRegular, 4, null));
        Object systemService = getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        final ClipboardManager clipboardManager = (ClipboardManager) systemService;
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CopyPasteInfo$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CopyPasteInfo._init_$lambda$0(CopyPasteInfo.this, clipboardManager, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyPasteInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentCopyPasteInfoBinding inflate = UiComponentCopyPasteInfoBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ImageView imageView = inflate.imageViewCopy;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("copy-01");
        Context context2 = inflate.imageViewCopy.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context2, 16, 0, R.color.AccentBasePrimaryRegular, 4, null));
        Object systemService = getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        final ClipboardManager clipboardManager = (ClipboardManager) systemService;
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CopyPasteInfo$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CopyPasteInfo._init_$lambda$0(CopyPasteInfo.this, clipboardManager, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyPasteInfo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentCopyPasteInfoBinding inflate = UiComponentCopyPasteInfoBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ImageView imageView = inflate.imageViewCopy;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("copy-01");
        Context context2 = inflate.imageViewCopy.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context2, 16, 0, R.color.AccentBasePrimaryRegular, 4, null));
        Object systemService = getContext().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        final ClipboardManager clipboardManager = (ClipboardManager) systemService;
        setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.CopyPasteInfo$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CopyPasteInfo._init_$lambda$0(CopyPasteInfo.this, clipboardManager, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.moneyfarm.ui.CopyPasteInfo$1$timer$1] */
    public static final void _init_$lambda$0(final CopyPasteInfo copyPasteInfo, ClipboardManager clipboardManager, View view) {
        copyPasteInfo.setEnabled(false);
        clipboardManager.setPrimaryClip(ClipData.newPlainText(VALUE_LABEL, copyPasteInfo.binding.textViewValue.getText()));
        ?? r2 = new CountDownTimer() { // from class: com.moneyfarm.ui.CopyPasteInfo$1$timer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2000L, 2000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                CopyPasteInfo.this.toggleCopyIcon();
                CopyPasteInfo.this.setEnabled(true);
            }
        };
        isNotAttached.performHapticFeedback(copyPasteInfo);
        copyPasteInfo.toggleCopyIcon();
        r2.start();
    }

    public final void setLabel(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.binding.textViewLabel.setText(label);
    }

    public final void setValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.textViewValue.setText(value);
    }

    public final void setAction(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleCopyIcon() {
        boolean z = this.mCopied;
        this.mCopied = !z;
        if (!z) {
            ImageView imageView = this.binding.imageViewCopy;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
            Context context = this.binding.imageViewCopy.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(IconInterface.drawable$default(icon, context, 16, 0, R.color.AccentBasePrimaryRegular, 4, null));
            return;
        }
        ImageView imageView2 = this.binding.imageViewCopy;
        HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("copy-01");
        Context context2 = this.binding.imageViewCopy.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView2.setImageDrawable(IconInterface.drawable$default(icon2, context2, 16, 0, R.color.AccentBasePrimaryRegular, 4, null));
    }
}
