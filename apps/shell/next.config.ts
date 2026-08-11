import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  /* config options here */
  transpilePackages: ["@shopsphere/ui", "@shopsphere/types"],
  async rewrites() {
    return [
      // Proxy Home Page to mfe-home (Port 3001)
      {
        source: "/",
        destination: "http://localhost:3001/",
      },
      // Proxy Category Pages to mfe-category (Port 3002)
      {
        source: "/category",
        destination: "http://localhost:3002/",
      },
      {
        source: "/category/:path*",
        destination: "http://localhost:3002/:path*",
      },
      // Proxy Product Pages to mfe-product (Port 3003)
      {
        source: "/product",
        destination: "http://localhost:3003/",
      },
      {
        source: "/product/:path*",
        destination: "http://localhost:3003/:path*",
      },
    ];
  },
};

export default nextConfig;
