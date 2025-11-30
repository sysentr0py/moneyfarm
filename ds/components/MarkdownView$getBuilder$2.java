package com.moneyfarm.ds.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.MarkwonTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Link;

/* compiled from: MarkdownView.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/moneyfarm/ds/components/MarkdownView$getBuilder$2", "Lio/noties/markwon/AbstractMarkwonPlugin;", "configureTheme", "", "builder", "Lio/noties/markwon/core/MarkwonTheme$Builder;", "configureSpansFactory", "Lio/noties/markwon/MarkwonSpansFactory$Builder;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarkdownView$getBuilder$2 extends AbstractMarkwonPlugin {
    final /* synthetic */ Context $context;
    final /* synthetic */ MarkdownView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MarkdownView$getBuilder$2(Context context, MarkdownView markdownView) {
        this.$context = context;
        this.this$0 = markdownView;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureTheme(MarkwonTheme.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.configureTheme(builder.headingBreakHeight(this.$context.getResources().getDimensionPixelSize(R.dimen.MarkdownHeadingBreakHeight)).listItemColor(DSExtensionsKt.tokenToColor(this.$context, R.color.InterfaceNeutralRegular)));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final Context context = this.$context;
        final MarkdownView markdownView = this.this$0;
        super.configureSpansFactory(builder.appendFactory(Link.class, new SpanFactory() { // from class: com.moneyfarm.ds.components.MarkdownView$getBuilder$2$$ExternalSyntheticLambda0
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                Object configureSpansFactory$lambda$0;
                configureSpansFactory$lambda$0 = MarkdownView$getBuilder$2.configureSpansFactory$lambda$0(context, markdownView, markwonConfiguration, renderProps);
                return configureSpansFactory$lambda$0;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object configureSpansFactory$lambda$0(Context context, MarkdownView markdownView, MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        int i;
        Intrinsics.checkNotNullParameter(markwonConfiguration, "<unused var>");
        Intrinsics.checkNotNullParameter(renderProps, "<unused var>");
        LinkSimple.Companion companion = LinkSimple.INSTANCE;
        i = markdownView.mLinkColorRes;
        return companion.getTypefaceSpan(context, i);
    }
}
