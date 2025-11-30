package com.moneyfarm.ds.components;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.Illustration;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.ListItem;

/* compiled from: MarkdownView.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/moneyfarm/ds/components/MarkdownView$MarkdownList$render$2", "Lio/noties/markwon/AbstractMarkwonPlugin;", "configureSpansFactory", "", "builder", "Lio/noties/markwon/MarkwonSpansFactory$Builder;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownView$MarkdownList$render$2 extends AbstractMarkwonPlugin {
    final /* synthetic */ MarkdownView $parent;
    final /* synthetic */ MarkdownView.MarkdownList this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MarkdownView$MarkdownList$render$2(MarkdownView.MarkdownList markdownList, MarkdownView markdownView) {
        this.this$0 = markdownList;
        this.$parent = markdownView;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Pair<Illustration, Integer> illustrationAndColourRes = this.this$0.getIllustrationAndColourRes();
        Illustration component1 = illustrationAndColourRes.component1();
        Integer component2 = illustrationAndColourRes.component2();
        final Drawable drawable = null;
        if (component1 instanceof Illustration.Drawable) {
            Drawable drawable2 = ContextCompat.getDrawable(this.$parent.getContext(), ((Illustration.Drawable) component1).m11297unboximpl());
            if (drawable2 != null) {
                if (component2 != null) {
                    drawable2.setTint(component2.intValue());
                }
                drawable = drawable2;
            }
        } else if (component1 instanceof Illustration.Icon) {
            IconInterface m11304unboximpl = ((Illustration.Icon) component1).m11304unboximpl();
            Context context = this.$parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = IconInterface.drawable$default(m11304unboximpl, context, Unicons.Common.Check.getSize(), 0, component2 != null ? component2.intValue() : R.color.InterfaceNeutralRegular, 4, null);
        } else if (!(component1 instanceof Illustration.Url)) {
            throw new NoWhenBranchMatchedException();
        }
        if (drawable != null) {
            final MarkdownView markdownView = this.$parent;
            super.configureSpansFactory(builder.setFactory(ListItem.class, new SpanFactory() { // from class: com.moneyfarm.ds.components.MarkdownView$MarkdownList$render$2$$ExternalSyntheticLambda0
                @Override // io.noties.markwon.SpanFactory
                public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                    Object configureSpansFactory$lambda$2$lambda$1;
                    configureSpansFactory$lambda$2$lambda$1 = MarkdownView$MarkdownList$render$2.configureSpansFactory$lambda$2$lambda$1(MarkdownView.this, drawable, markwonConfiguration, renderProps);
                    return configureSpansFactory$lambda$2$lambda$1;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object configureSpansFactory$lambda$2$lambda$1(MarkdownView markdownView, Drawable drawable, MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        Intrinsics.checkNotNullParameter(markwonConfiguration, "<unused var>");
        Intrinsics.checkNotNullParameter(renderProps, "<unused var>");
        Context context = markdownView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new MarkdownView.ListItemSpan(context, drawable);
    }
}
