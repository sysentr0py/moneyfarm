package com.moneyfarm.ds.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.MarkdownView;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.StrongEmphasis;

/* compiled from: MarkdownView.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/moneyfarm/ds/components/MarkdownView$MarkdownHeading$render$2", "Lio/noties/markwon/AbstractMarkwonPlugin;", "configureSpansFactory", "", "builder", "Lio/noties/markwon/MarkwonSpansFactory$Builder;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownView$MarkdownHeading$render$2 extends AbstractMarkwonPlugin {
    final /* synthetic */ MarkdownView $parent;
    final /* synthetic */ MarkdownView.MarkdownHeading this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MarkdownView$MarkdownHeading$render$2(MarkdownView markdownView, MarkdownView.MarkdownHeading markdownHeading) {
        this.$parent = markdownView;
        this.this$0 = markdownHeading;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object configureSpansFactory$lambda$0(MarkdownView markdownView, MarkdownView.MarkdownHeading markdownHeading, MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        int i;
        Intrinsics.checkNotNullParameter(markwonConfiguration, "<unused var>");
        Intrinsics.checkNotNullParameter(renderProps, "<unused var>");
        Context context = markdownView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        i = markdownHeading.style;
        return new MarkdownView.HeadingHighlightStyleSpan(context, i, markdownHeading.getHighlightedTextColorRes());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final MarkdownView markdownView = this.$parent;
        final MarkdownView.MarkdownHeading markdownHeading = this.this$0;
        builder.setFactory(StrongEmphasis.class, new SpanFactory() { // from class: com.moneyfarm.ds.components.MarkdownView$MarkdownHeading$render$2$$ExternalSyntheticLambda0
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                Object configureSpansFactory$lambda$0;
                configureSpansFactory$lambda$0 = MarkdownView$MarkdownHeading$render$2.configureSpansFactory$lambda$0(MarkdownView.this, markdownHeading, markwonConfiguration, renderProps);
                return configureSpansFactory$lambda$0;
            }
        });
        super.configureSpansFactory(builder);
    }
}
