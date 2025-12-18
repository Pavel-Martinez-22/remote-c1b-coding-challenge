const path = require('path');
const webpack = require('webpack');
const HtmlWebPackPlugin = require('html-webpack-plugin');

module.exports = () => {
    return {
        entry: path.join(__dirname, 'src', 'index.js'),
        output: {
            path: path.join(__dirname, 'build'),
            filename: 'index.js'
        },
        devServer: {
            historyApiFallback: true,
            port: 1234
        },
        resolve: {
            extensions: ['.js', '.jsx', '.ts', '.tsx', '.css', '.scss']
        },
        module: {
            rules: [
                {
                    test: /\.(js|jsx|ts|tsx)$/,
                    use: {
                        loader: 'babel-loader',
                        options: {
                            envName: 'dist-prod',
                            presets: [
                                '@babel/preset-react',
                                '@babel/preset-env',
                                '@babel/preset-typescript',
                            ],
                        },
                    },
                },
                {
                    test: /\.s?css$/,
                    use: ['style-loader', 'css-loader', 'sass-loader']
                },
                {
                    test: /\.(png|jpe?g|gif|svg|webp)$/,
                    type: 'asset/inline'
                }
            ]
        },
        plugins: [
            new HtmlWebPackPlugin({
                template: path.resolve( __dirname, 'public/index.html' ),
                filename: 'index.html',
                publicPath: '.'
            }),
        ]
    }
}